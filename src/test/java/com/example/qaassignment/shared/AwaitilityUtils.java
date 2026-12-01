package com.example.qaassignment.shared;

import java.time.Duration;
import java.util.concurrent.Callable;

import static org.awaitility.Awaitility.await;

public class AwaitilityUtils {

    public static void waitForCondition(Callable<Boolean> condition, long timeoutSeconds, long pollIntervalSeconds) {
        if (condition == null) {
            throw new IllegalArgumentException("Condition cannot be null");
        }
        if (timeoutSeconds <= 0 || pollIntervalSeconds <= 0) {
            throw new IllegalArgumentException("Timeout and poll interval must be positive");
        }
        await().atMost(Duration.ofSeconds(timeoutSeconds))
                .pollInterval(Duration.ofSeconds(pollIntervalSeconds))
                .ignoreExceptions()
                .until(condition);
    }
}

