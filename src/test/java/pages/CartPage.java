package pages;

import com.microsoft.playwright.*;

public class CartPage {

    private final Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    private Locator cartItems() {
        return page.locator(".cart_item");
    }

    private Locator removeButton() {
        return page.locator("button[data-test^='remove']").first();
    }

    public int getItemCount() {
        return cartItems().count();
    }

    public void removeItem() {
        removeButton().click();
    }
}
