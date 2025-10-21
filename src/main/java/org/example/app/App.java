package org.example.app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        AppConfig config = new AppConfig("Maven Java CLI App", "1.0.0-SNAPSHOT");
        logger.info("Starting {} v{}", config.appName(), config.version());
        System.out.println("Hello from " + config.appName() + "!");
        logger.info("Application finished.");
    }

    public String getGreeting() {
        AppConfig config = new AppConfig("Maven Java CLI App", "1.0.0-SNAPSHOT");
        return "Hello from " + config.appName() + "!";
    }
}
