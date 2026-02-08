package utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;

public class AllureTestWatcher implements TestWatcher {

    private final Page page;

    public AllureTestWatcher(Page page) {
        this.page = page;
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        attachScreenshot();
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    byte[] attachScreenshot() {
        return page.screenshot();
    }
}
