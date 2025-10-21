package org.example.app;

/**
 * Immutable configuration for the application.
 * @param appName The name of the application.
 * @param version The version of the application.
 */
public record AppConfig(String appName, String version) {
    // A compact constructor can be added here if needed for validation or complex initialization
    public AppConfig {
        if (appName == null || appName.isBlank()) {
            throw new IllegalArgumentException("App name cannot be null or empty");
        }
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("Version cannot be null or empty");
        }
    }
}
