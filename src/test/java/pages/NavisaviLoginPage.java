package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavisaviLoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-submit")
    private WebElement submitButton;

    @FindBy(css = "a[href='/register']")
    private WebElement registerLink;

    @FindBy(css = "a[href='/reset-password']")
    private WebElement forgotPasswordLink;

    public NavisaviLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailField));
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submitButton.click();
    }

    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink));
        registerLink.click();
    }

    public void clickForgotPassword() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink));
        forgotPasswordLink.click();
    }

    public boolean isErrorDisplayed() {
        try {
            // Try multiple selectors — React/Next.js apps use toast notifications, inline errors, or role=alert
            WebElement error = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(
                                    "[role='alert'], " +
                                    "[aria-invalid='true'], " +
                                    "[data-slot='form-message'], " +
                                    ".text-destructive, " +
                                    ".text-red-500, " +
                                    "[class*='toast'], " +
                                    "[class*='Toast'], " +
                                    "[class*='error'], " +
                                    "[class*='Error'], " +
                                    "li[role='status']"
                            )
                    )
            );
            return error.isDisplayed();
        } catch (Exception e) {
            // Fallback: if still on login page after submit, login failed
            return driver.getCurrentUrl().contains("/login");
        }
    }

    public boolean isValidationErrorDisplayed() {
        try {
            String validationMsg = emailField.getAttribute("validationMessage");
            if (validationMsg != null && !validationMsg.isEmpty()) {
                return true;
            }
            return isErrorDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("/login");
    }
}
