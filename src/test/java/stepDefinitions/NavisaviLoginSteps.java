package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.NavisaviLoginPage;
import utils.ConfigReader;
import utils.DriverManager;

import java.time.Duration;

public class NavisaviLoginSteps {

    private NavisaviLoginPage loginPage;

    @Given("the user is on the Navisavi login page")
    public void theUserIsOnTheNavisaviLoginPage() {
        DriverManager.getDriver().get(ConfigReader.get("base.url") + "/login");
        loginPage = new NavisaviLoginPage(DriverManager.getDriver());
    }

    @When("the user enters {string} credentials")
    public void theUserEntersCredentials(String userType) {
        // Reads <userType>.email and <userType>.password from config.properties
        // e.g. "valid" -> valid.email, valid.password
        // e.g. "invalid" -> invalid.email, invalid.password
        loginPage.enterEmail(ConfigReader.get(userType + ".email"));
        loginPage.enterPassword(ConfigReader.get(userType + ".password"));
    }

    @And("the user clicks the submit button")
    public void theUserClicksTheSubmitButton() {
        loginPage.clickSubmit();
    }

    @Then("the user should be logged in successfully")
    public void theUserShouldBeLoggedInSuccessfully() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("/login"),
                "User is still on login page. Login may have failed. Current URL: " + currentUrl);
    }

    @Then("a login error message should be displayed")
    public void aLoginErrorMessageShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected an error message after invalid login but none was found");
    }

    @Then("a validation error should be displayed")
    public void aValidationErrorShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isValidationErrorDisplayed(),
                "Expected a validation error for empty fields but none was found");
    }

    @When("the user clicks on the Register link")
    public void theUserClicksOnTheRegisterLink() {
        loginPage.clickRegister();
    }

    @Then("the user should be on the Register page")
    public void theUserShouldBeOnTheRegisterPage() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("/register"));
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/register"),
                "User is not on the Register page");
    }

    @When("the user clicks on the Forgot Password link")
    public void theUserClicksOnTheForgotPasswordLink() {
        loginPage.clickForgotPassword();
    }

    @Then("the user should be on the Reset Password page")
    public void theUserShouldBeOnTheResetPasswordPage() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("/reset-password"));
        Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("/reset-password"),
                "User is not on the Reset Password page");
    }
}
