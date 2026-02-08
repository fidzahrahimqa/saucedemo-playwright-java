package pages;

import com.microsoft.playwright.*;

public class ProductsPage {

    private final Page page;

    public ProductsPage(Page page) {
        this.page = page;
    }

    private Locator inventoryList() {
        return page.locator(".inventory_list");
    }

    private Locator firstAddToCartButton() {
        return page.locator(".inventory_item button").first();
    }

    private Locator cartBadge() {
        return page.locator(".shopping_cart_badge");
    }

    private Locator cartLink() {
        return page.locator(".shopping_cart_link");
    }

    public boolean isDisplayed() {
        return inventoryList().isVisible();
    }

    public void addFirstProductToCart() {
        firstAddToCartButton().click();
    }

    public int getCartCount() {
        return Integer.parseInt(cartBadge().textContent());
    }

    public void openCart() {
        cartLink().click();
    }
}
