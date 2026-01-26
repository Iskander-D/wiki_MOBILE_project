package test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import drivers.BrowserStackDriver;
import drivers.LocalDriver;
import helpers.Attach;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class TestBase {

    private static final String DEVICE_HOST = System.getProperty("deviceHost", "local");
    @BeforeAll
    static void configureDriver() {
        String host = DEVICE_HOST.toLowerCase().trim();

        switch (host) {
            case "browserstack", "bs", "remote-bs" -> {
                Configuration.browser = BrowserStackDriver.class.getName();
            }
            case "local", "emulation", "emulator" -> {
                Configuration.browser = LocalDriver.class.getName();

            }
            default -> throw new IllegalArgumentException("Неизвестный deviceHost: " + host +
                    ". Допустимые: local, emulation, browserstack, bs, remote-bs");
        }

        Configuration.browserSize = null;
        Configuration.timeout = 30000;
        Configuration.pageLoadTimeout = 30000;
        Configuration.pageLoadStrategy = "eager";

    }


    @BeforeEach
    void beforeEach() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
        open();
    }

    @AfterEach
    void afterEach() {
        if (DEVICE_HOST.equals("remote")) {
            Attach.pageSource();

            String sessionId = Selenide.sessionId().toString();
            closeWebDriver();

            Attach.addVideo(sessionId);
        }
        if (DEVICE_HOST.equals("local")) {
            Attach.screenshotAs("Last screenshot");
            Attach.pageSource();

            closeWebDriver();
        }
    }
}
