package com.practicetestautomation.tests;

import com.practicetestautomation.config.TestConfig;
import com.practicetestautomation.driver.WebDriverFactory;
import com.practicetestautomation.support.DriverHolder;
import com.practicetestautomation.support.ScreenshotOnFailureExtension;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

@ExtendWith(ScreenshotOnFailureExtension.class)
public abstract class BaseUiTest {

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.create();
        DriverHolder.set(driver);
    }

    @AfterEach
    void tearDown() {
        pauseForVisualReview();
        if (driver != null) {
            driver.quit();
        }
        DriverHolder.clear();
    }

    private void pauseForVisualReview() {
        if (driver == null || TestConfig.headless()) {
            return;
        }

        long pauseMillis = TestConfig.demoPauseMillis();
        if (pauseMillis <= 0L) {
            return;
        }

        try {
            Thread.sleep(pauseMillis);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
