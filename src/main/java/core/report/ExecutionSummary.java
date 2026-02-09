package core.report;

import io.qameta.allure.Allure;

import java.lang.management.ManagementFactory;
import java.time.Duration;
import java.time.Instant;

public final class ExecutionSummary {

    private static Instant startTime;

    private ExecutionSummary() {}

    public static void start() {
        startTime = Instant.now();
    }

    public static void publish() {

        Duration duration = Duration.between(startTime, Instant.now());

        String summary = """
                Execution Summary
                ------------------
                Duration  : %s
                JVM       : %s
                Threads   : %s
                OS        : %s
                """.formatted(
                duration,
                ManagementFactory.getRuntimeMXBean().getVmName(),
                Thread.activeCount(),
                System.getProperty("os.name")
        );

        Allure.addAttachment("Execution Summary", summary);
    }
}

