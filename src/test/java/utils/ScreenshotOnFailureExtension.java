package utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class ScreenshotOnFailureExtension implements TestWatcher {

    private static final ThreadLocal<Page> pageHolder = new ThreadLocal<>();

    public static void setPage(Page page) {
        pageHolder.set(page);
    }

    public static void clear() {
        pageHolder.remove();
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        Page page = pageHolder.get();
        if (page != null) {
            attachScreenshot(page);
        }
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    byte[] attachScreenshot(Page page) {
        return page.screenshot();
    }
}
