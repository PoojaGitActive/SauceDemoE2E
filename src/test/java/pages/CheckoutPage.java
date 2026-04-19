package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import browsers.BrowserManager;

public class CheckoutPage {
    private Page page;

    public CheckoutPage() {
    }

    private Page getPage() {
        if (page == null) {
            page = BrowserManager.getInstance().getPage();
        }
        return page;
    }

    public void addToCart(String productName) {
        Locator productCard = getPage().locator(".inventory_item")
                .filter(new Locator.FilterOptions().setHasText(productName));
        productCard.locator("button").click();
    }

    public void navigateToCart() {
        getPage().locator(".shopping_cart_link").click();
    }

    public void clickCheckout() {
        getPage().locator("[data-test='checkout']").click();
    }

    public void enterFirstName(String firstName) {
        getPage().locator("[data-test='firstName']").fill(firstName);
    }

    public void enterLastName(String lastName) {
        getPage().locator("[data-test='lastName']").fill(lastName);
    }

    public void enterZipCode(String zipCode) {
        getPage().locator("[data-test='postalCode']").fill(zipCode);
    }

    public void clickContinue() {
        getPage().locator("[data-test='continue']").click();
    }

    public boolean isOrderSummaryDisplayed() {
        try {
            getPage().locator(".checkout_summary_container").waitFor();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickFinish() {
        getPage().locator("[data-test='finish']").click();
    }

    public boolean isConfirmationMessageDisplayed(String expectedText) {
        try {
            Locator confirmationHeader = getPage().locator(".complete-header");
            confirmationHeader.waitFor();
            String actualText = confirmationHeader.textContent();
            return actualText != null && actualText.contains(expectedText);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorMessageDisplayed(String expectedText) {
        try {
            Locator errorMessage = getPage().locator("[data-test='error']");
            errorMessage.waitFor();
            String actualText = errorMessage.textContent();
            return actualText != null && actualText.contains(expectedText);
        } catch (Exception e) {
            return false;
        }
    }
}
