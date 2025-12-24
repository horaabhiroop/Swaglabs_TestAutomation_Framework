package utils;

import java.time.Duration;

/**
 * Class to hold constant values used across the application.
 * Timeout is configurable via config.properties.
 */
public class CONSTANTS {
    
    /**
     * Gets timeout duration from configuration or returns default.
     * @return Duration based on config.properties or default 20 seconds
     */
    public static Duration getTimeout() {
        try {
            String timeoutValue = PropReader.getProperty("timeout");
            int timeoutSeconds = Integer.parseInt(timeoutValue);
            if (timeoutSeconds > 0) {
                return Duration.ofSeconds(timeoutSeconds);
            }
        } catch (Exception e) {
            // If timeout not configured or invalid, use default
        }
        return Duration.ofSeconds(20); // Default timeout
    }
    
    /**
     * Default timeout constant (20 seconds).
     * Use getTimeout() for configurable timeout.
     */
    @Deprecated
    public static final Duration TIMEOUT = Duration.ofSeconds(20);
    
    //    Message
    public static final String CONFIRMATION_MESSAGE = "Thank you for your order!";
}
