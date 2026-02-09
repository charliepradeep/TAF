package utils;

import core.driver.DriverManager;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Interaction;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.Pause;

import java.time.Duration;
import java.util.List;

public final class GestureUtils {

    private static final PointerInput FINGER =
            new PointerInput(PointerInput.Kind.TOUCH, "finger");

    private GestureUtils() {
        // Utility class
    }

    /* -------------------- PUBLIC API -------------------- */

    // Tap
    public static void tap(int x, int y) {
        perform(singleFingerSequence(
                move(x, y, Duration.ZERO),
                pointerDown(),
                pointerUp()
        ));
    }

    public static void tap(WebElement element) {
        Point c = centerOf(element);
        tap(c.getX(), c.getY());
    }

    // Long Press
    public static void longPress(WebElement element, Duration hold) {
        Point c = centerOf(element);
        perform(singleFingerSequence(
                move(c.getX(), c.getY(), Duration.ZERO),
                pointerDown(),
                pause(hold),
                pointerUp()
        ));
    }

    // Scroll (slow)
    public static void scroll(WebElement element, int yOffset) {
        Point c = centerOf(element);
        perform(singleFingerSequence(
                move(c.getX(), c.getY(), Duration.ZERO),
                pointerDown(),
                move(c.getX(), c.getY() + yOffset, Duration.ofMillis(1200)),
                pointerUp()
        ));
    }

    // Swipe (fast)
    public static void swipe(int startX, int startY, int endX, int endY) {
        perform(singleFingerSequence(
                move(startX, startY, Duration.ZERO),
                pointerDown(),
                move(endX, endY, Duration.ofMillis(300)),
                pointerUp()
        ));
    }

    // Double Tap
    public static void doubleTap(WebElement element) {
        Point c = centerOf(element);
        perform(singleFingerSequence(
                move(c.getX(), c.getY(), Duration.ZERO),
                pointerDown(),
                pointerUp(),
                pause(Duration.ofMillis(120)),
                pointerDown(),
                pointerUp()
        ));
    }

    // Pinch (Zoom Out)
    public static void pinch(int centerX, int centerY) {
        perform(List.of(
                fingerSequence(centerX - 200, centerY, centerX - 50, centerY),
                fingerSequence(centerX + 200, centerY, centerX + 50, centerY)
        ));
    }

    // Zoom (Zoom In)
    public static void zoom(int centerX, int centerY) {
        perform(List.of(
                fingerSequence(centerX - 50, centerY, centerX - 250, centerY),
                fingerSequence(centerX + 50, centerY, centerX + 250, centerY)
        ));
    }

    /* -------------------- CORE EXECUTION -------------------- */

    private static void perform(Sequence sequence) {
        DriverManager.getMobileDriver().perform(List.of(sequence));
    }

    private static void perform(List<Sequence> sequences) {
        DriverManager.getMobileDriver().perform(sequences);
    }

    /* -------------------- SEQUENCE BUILDERS -------------------- */

    private static Sequence singleFingerSequence(Interaction... actions) {
        Sequence seq = new Sequence(FINGER, 1);
        for (Interaction action : actions) {
            seq.addAction(action);
        }
        return seq;
    }

    private static Sequence fingerSequence(int startX, int startY,
                                           int endX, int endY) {
        return singleFingerSequence(
                move(startX, startY, Duration.ZERO),
                pointerDown(),
                move(endX, endY, Duration.ofMillis(800)),
                pointerUp()
        );
    }

    /* -------------------- INTERACTION HELPERS -------------------- */

    private static Interaction move(int x, int y, Duration duration) {
        return FINGER.createPointerMove(
                duration,
                PointerInput.Origin.viewport(),
                x, y
        );
    }

    private static Interaction pointerDown() {
        return FINGER.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()
        );
    }

    private static Interaction pointerUp() {
        return FINGER.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()
        );
    }

    private static Interaction pause(Duration duration) {
        return new Pause(FINGER, duration);
    }

    /* -------------------- ELEMENT UTIL -------------------- */

    private static Point centerOf(WebElement element) {
        Point p = element.getLocation();
        return new Point(
                p.getX() + element.getSize().getWidth() / 2,
                p.getY() + element.getSize().getHeight() / 2
        );
    }
}
