package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import browsers.BrowserManager;

public class LoginPage {
    private Page page;

    public LoginPage() {
    }

    private Page getPage() {
        if (page == null) {
            page = BrowserManager.getInstance().getPage();
        }
        return page;
    }

    public boolean isLoginPageLoaded() {
        try {
            getPage().locator("#login-button").waitFor();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void enterUsername(String username) {
        getPage().locator("#user-name").fill(username);
    }

    public void enterPassword(String password) {
        getPage().locator("#password").fill(password);
    }

    public void clickLoginButton() {
        getPage().locator("#login-button").click();
    }

    public boolean isRedirectedToProductsPage() {
        try {
            getPage().waitForURL("**/inventory.html");
            return getPage().url().contains("inventory.html");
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
