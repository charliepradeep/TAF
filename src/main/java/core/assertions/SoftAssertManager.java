package core.assertions;

import org.testng.asserts.SoftAssert;

public final class SoftAssertManager {

    private static final ThreadLocal<SoftAssert> SOFT_ASSERT =
            ThreadLocal.withInitial(SoftAssert::new);

    private SoftAssertManager() {}

    public static SoftAssert get() {
        return SOFT_ASSERT.get();
    }

    public static void clear() {
        SOFT_ASSERT.remove();
    }

    public static void assertEquals(Object actual, Object expected, String message) {
        SOFT_ASSERT.get().assertEquals(actual, expected, message);
    }

    public static void assertTrue(boolean condition, String message) {
        SOFT_ASSERT.get().assertTrue(condition, message);
    }

    public static void assertNotNull(Object object, String message) {
        SOFT_ASSERT.get().assertNotNull(object, message);
    }



    public static void assertAll() {
        try {
            SOFT_ASSERT.get().assertAll();
        } finally {
            SOFT_ASSERT.remove();
        }
    }
}
