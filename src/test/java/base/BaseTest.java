package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import utils.ScreenshotOnFailureExtension;
import io.qameta.allure.junit5.AllureJunit5;

@ExtendWith(ScreenshotOnFailureExtension.class)
public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeEach
    void setup() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setChannel("chrome") 
        );

        page = browser.newPage();
        page.navigate("https://www.saucedemo.com/");

        // register page for screenshot-on-failure
        ScreenshotOnFailureExtension.setPage(page);
    }

    @AfterEach
    void tearDown() {
        ScreenshotOnFailureExtension.clear();

        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
