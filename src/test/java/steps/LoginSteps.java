package steps;

import io.cucumber.java.en.*;
import pages.LoginPage;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {
    private LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage();
    }

    @Given("the Saucedemo login page is loaded")
    public void theSaucedemoLoginPageIsLoaded() {
        assertThat(loginPage.isLoginPageLoaded())
                .as("Saucedemo login page should be loaded")
                .isTrue();
    }

    @When("I enter {string} in the username field")
    public void iEnterInTheUsernameField(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter {string} in the password field")
    public void iEnterInThePasswordField(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click the Login button")
    public void iClickTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("I should be redirected to the products page")
    public void iShouldBeRedirectedToTheProductsPage() {
        assertThat(loginPage.isRedirectedToProductsPage())
                .as("User should be redirected to the products/inventory page")
                .isTrue();
    }

    @Then("an error message should appear containing {string}")
    public void anErrorMessageShouldAppearContaining(String expectedText) {
        assertThat(loginPage.isErrorMessageDisplayed(expectedText))
                .as("Error message should contain '%s'", expectedText)
                .isTrue();
    }
}
