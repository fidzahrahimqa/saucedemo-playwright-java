package pages;

import com.microsoft.playwright.*;

public class LoginPage {

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    private Locator username() {
        return page.locator("#user-name");
    }

    private Locator password() {
        return page.locator("#password");
    }

    private Locator loginButton() {
        return page.locator("#login-button");
    }

    private Locator errorMessage() {
        return page.locator("[data-test='error']");
    }

    public void login(String user, String pass) {
        username().fill(user);
        password().fill(pass);
        loginButton().click();
    }

    public boolean isErrorDisplayed() {
        return errorMessage().isVisible();
    }
}
