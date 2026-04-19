package steps;

import io.cucumber.java.en.*;
import pages.CheckoutPage;
import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutSteps {
    private CheckoutPage checkoutPage;

    public CheckoutSteps() {
        this.checkoutPage = new CheckoutPage();
    }

    @And("I add {string} to the cart")
    public void iAddToTheCart(String productName) {
        checkoutPage.addToCart(productName);
    }

    @And("I navigate to the cart page")
    public void iNavigateToTheCartPage() {
        checkoutPage.navigateToCart();
    }

    @And("I click the Checkout button")
    public void iClickTheCheckoutButton() {
        checkoutPage.clickCheckout();
    }

    @When("I enter {string} in the first name field")
    public void iEnterInTheFirstNameField(String firstName) {
        checkoutPage.enterFirstName(firstName);
    }

    @When("I enter {string} in the last name field")
    public void iEnterInTheLastNameField(String lastName) {
        checkoutPage.enterLastName(lastName);
    }

    @When("I enter {string} in the zip code field")
    public void iEnterInTheZipCodeField(String zipCode) {
        checkoutPage.enterZipCode(zipCode);
    }

    @When("I click the Continue button")
    public void iClickTheContinueButton() {
        checkoutPage.clickContinue();
    }

    @Then("the order summary page should be displayed")
    public void theOrderSummaryPageShouldBeDisplayed() {
        assertThat(checkoutPage.isOrderSummaryDisplayed())
                .as("Order summary page should be displayed")
                .isTrue();
    }

    @When("I click the Finish button")
    public void iClickTheFinishButton() {
        checkoutPage.clickFinish();
    }

    @Then("the confirmation message should display {string}")
    public void theConfirmationMessageShouldDisplay(String expectedText) {
        assertThat(checkoutPage.isConfirmationMessageDisplayed(expectedText))
                .as("Confirmation message should display '%s'", expectedText)
                .isTrue();
    }
}
