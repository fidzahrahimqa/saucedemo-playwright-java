package tests.standarduser;

import base.BaseTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.*;
import utils.TestData;

@Epic("SauceDemo")
@Feature("Standard User Flow")
@Owner("QA-Fidzah")
public class StandardUserTests extends BaseTest {

    @Test
    @Tag("smoke")
    @Tag("regression")
    @Story("Login")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("TC_SU_01")
    @DisplayName("TC_SU_01 – Standard user can login successfully")
    void TC_SU_01_valid_login() {
        LoginPage loginPage = new LoginPage(page);
        ProductsPage productsPage = new ProductsPage(page);

        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
        Assertions.assertTrue(productsPage.isDisplayed());
    }

    @Test
    @Tag("regression")
    @Story("Login")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("TC_SU_02")
    @DisplayName("TC_SU_02 – Error shown for invalid password")
    void TC_SU_02_invalid_password() {
        LoginPage loginPage = new LoginPage(page);

        loginPage.login(TestData.STANDARD_USER, TestData.INVALID_PASSWORD);
        Assertions.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test
    @Tag("smoke")
    @Tag("regression")
    @Story("Products")
    @Severity(SeverityLevel.NORMAL)
    @TmsLink("TC_SU_03")
    @DisplayName("TC_SU_03 – Products list is visible")
    void TC_SU_03_view_products_list() {
        LoginPage loginPage = new LoginPage(page);
        ProductsPage productsPage = new ProductsPage(page);

        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
        Assertions.assertTrue(productsPage.isDisplayed());
    }

    @Test
    @Tag("regression")
    @Story("Cart")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("TC_SU_04")
    @DisplayName("TC_SU_04 – User can add product to cart")
    void TC_SU_04_add_product_to_cart() {
        LoginPage loginPage = new LoginPage(page);
        ProductsPage productsPage = new ProductsPage(page);

        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
        productsPage.addFirstProductToCart();

        Assertions.assertEquals(1, productsPage.getCartCount());
    }

    @Test
    @Tag("regression")
    @Story("Cart")
    @Severity(SeverityLevel.NORMAL)
    @TmsLink("TC_SU_05")
    @DisplayName("TC_SU_05 – User can remove product from cart")
    void TC_SU_05_remove_product_from_cart() {
        LoginPage loginPage = new LoginPage(page);
        ProductsPage productsPage = new ProductsPage(page);
        CartPage cartPage = new CartPage(page);

        loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);
        productsPage.addFirstProductToCart();
        productsPage.openCart();

        Assertions.assertEquals(1, cartPage.getItemCount());
        cartPage.removeItem();
        Assertions.assertEquals(0, cartPage.getItemCount());
    }
}
