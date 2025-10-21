package org.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AppTest {

    @Test
    void appHasAGreeting() {
        App classUnderTest = new App();
        assertNotNull(classUnderTest.getGreeting(), "app should have a greeting");
    }

    @Test
    void appGreetingContainsAppName() {
        App classUnderTest = new App();
        String expectedAppName = new AppConfig("Maven Java CLI App", "1.0.0-SNAPSHOT").appName();
        assertEquals("Hello from " + expectedAppName + "!", classUnderTest.getGreeting());
    }
}
