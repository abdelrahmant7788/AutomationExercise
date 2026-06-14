package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.*;
import utils.AdBlockHelper;
import utils.DriverManager;
import utils.TestContext;

public class CartCheckoutSteps {

    private HomePage homePage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private PaymentPage paymentPage;

    public CartCheckoutSteps() {
        this.homePage = new HomePage(DriverManager.getDriver());
        this.productsPage = new ProductsPage(DriverManager.getDriver());
        this.cartPage = new CartPage(DriverManager.getDriver());
        this.checkoutPage = new CheckoutPage(DriverManager.getDriver());
        this.paymentPage = new PaymentPage(DriverManager.getDriver());
    }

    @When("I navigate to the Products page")
    public void iNavigateToTheProductsPage() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        homePage.clickProducts();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @And("I hover over a product and click Add to Cart")
    public void iHoverOverAProductAndClickAddToCart() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        productsPage.hoverAndAddFirstProductToCart();
        // Wait for modal animation to complete
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    @Then("I should see the product added confirmation message")
    public void iShouldSeeTheProductAddedConfirmationMessage() {
        Assert.assertTrue(productsPage.isCartSuccessMessageDisplayed(),
                "Product added to cart confirmation message not displayed.");
    }

    @When("I click on View Cart")
    public void iClickOnViewCart() {
        productsPage.clickViewCart();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("I should see the cart page with items")
    public void iShouldSeeTheCartPageWithItems() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(cartPage.isCartPageVisible(), "Cart page is not visible.");
        Assert.assertTrue(cartPage.isCartNotEmpty(), "Cart is empty, expected items.");
    }

    @When("I click on Proceed to Checkout")
    public void iClickOnProceedToCheckout() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        cartPage.clickProceedToCheckout();
    }

    @Then("I should see the delivery and billing address details")
    public void iShouldSeeTheDeliveryAndBillingAddressDetails() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(checkoutPage.isDeliveryAddressVisible(),
                "Delivery address is not visible on checkout page.");
        Assert.assertTrue(checkoutPage.isBillingAddressVisible(),
                "Billing address is not visible on checkout page.");
    }

    @When("I enter a comment {string} and click Place Order")
    public void iEnterACommentAndClickPlaceOrder(String comment) {
        checkoutPage.enterOrderComment(comment);
        checkoutPage.clickPlaceOrder();
    }

    @And("I enter payment details and confirm")
    public void iEnterPaymentDetailsAndConfirm() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        paymentPage.enterPaymentDetails(
                "Abdelrahman Tester", "4111111111111111",
                "123", "12", "2028"
        );
        paymentPage.clickPayAndConfirm();
    }

    @Then("I should see order placed successfully message")
    public void iShouldSeeOrderPlacedMessage() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertTrue(paymentPage.isOrderPlacedMessageVisible(),
                "Order placed success message is not visible.");
    }

    @When("I navigate to the Cart page directly")
    public void iNavigateToTheCartPageDirectly() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        homePage.clickCart();
        AdBlockHelper.removeAds(DriverManager.getDriver());
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        Assert.assertFalse(cartPage.isCartNotEmpty(),
                "Cart is expected to be empty but it has items.");
    }

    @And("I click on Proceed to Checkout without login")
    public void iClickOnProceedToCheckoutWithoutLogin() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        cartPage.clickProceedToCheckoutOnly();
    }

    @Then("I should see the register or login popup modal")
    public void iShouldSeeTheRegisterOrLoginPopupModal() {
        Assert.assertTrue(cartPage.isCheckoutModalVisible(),
                "The Register/Login checkout popup modal was not displayed.");
    }

    @And("I enter invalid payment details and confirm")
    public void iEnterInvalidPaymentDetailsAndConfirm() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        // Enter empty credentials to trigger invalid submission
        paymentPage.enterPaymentDetails("", "", "", "", "");
        paymentPage.clickPayAndConfirm();
    }

    @Then("the order should not be placed successfully")
    public void theOrderShouldNotBePlacedSuccessfully() {
        AdBlockHelper.removeAds(DriverManager.getDriver());
        // Verify that order placed success message is NOT visible
        Assert.assertFalse(paymentPage.isOrderPlacedMessageVisible(),
                "Order should not be placed successfully with invalid/empty payment info.");
        // Verify that we are still on the payment page
        Assert.assertTrue(paymentPage.isPaymentPageActive(),
                "Should still be on the payment page due to failed submission.");
    }
}
