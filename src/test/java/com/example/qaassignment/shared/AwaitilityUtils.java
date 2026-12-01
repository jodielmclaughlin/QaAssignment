package com.example.qaassignment.shared;

import java.time.Duration;
import java.util.concurrent.Callable;

import static org.awaitility.Awaitility.await;

public class AwaitilityUtils {
    private static final Duration DEFAULT_TIMEOUT =
            Duration.ofSeconds(10);

    private static final Duration DEFAULT_POLL_INTERVAL =
            Duration.ofMillis(500);
    private AwaitilityUtils() {
    }

    public static void waitForCondition(Callable<Boolean> condition) {
        if (condition == null) {
            throw new IllegalArgumentException(
                    "Condition cannot be null"
            );
        }

        await()
                .atMost(DEFAULT_TIMEOUT)
                .pollInterval(DEFAULT_POLL_INTERVAL)
                .ignoreExceptions()
                .until(condition);
    }
}

