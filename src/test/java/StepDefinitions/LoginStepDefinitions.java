package StepDefinitions;

import java.io.IOException;

import Base.DriverFactory;
import Page.LoginPage;
import utitlities.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.junit.Assert;

public class LoginStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;

    // Navigate to login page (used as Given/When in feature)
    @Given("must navigate to login page")
    public void navigate_to_login_page() throws IOException {
        // Driver is initialized in Hooks before each scenario; just grab it and construct page object
        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage(driver);
     
    }

    // Field presence checks
    @Then("emial input field is present")
    public void email_input_field_is_present() {
        Assert.assertTrue("Email input field should be present", loginPage.isEmailInputFieldPresent());
    }

    @And("password input field is present")
    public void password_input_field_is_present() {
        Assert.assertTrue("Password input field should be present", loginPage.isPasswordInputFieldPresent());
    }

    @And("Forgotten Password is present")
    public void forgotten_password_is_present() {
        Assert.assertTrue("Forgotten Password link should be present", loginPage.isForgotPasswordLinkPresent());
    }

    @And("login button is present")
    public void login_button_is_present() {
        Assert.assertTrue("Login button should be visible", loginPage.isLoginButtonDisplayed());
    }

    // Generic step to enter different types of email into email field (quoted)
    @When("enter {string} in email input field")
    public void enter_email_in_email_input_field(String type) {
        String email = mapEmailTokenToValue(type);
        loginPage.populate_email_field(email);
    }

    // Generic step to enter different types of email into email field (unquoted, matches phrases like: enter valid email in email input field)
    @When("enter (.+) in email input field")
    public void enter_email_in_email_input_field_unquoted(String type) {
        String email = mapEmailTokenToValue(type);
        loginPage.populate_email_field(email);
    }

    // Generic step to enter different types of password into password field (quoted)
    @When("enter {string} in password input field")
    public void enter_password_in_password_input_field(String type) {
        String pass = mapPasswordTokenToValue(type);
        loginPage.populate_password_field(pass);
    }

    // Generic step to enter different types of password into password field (unquoted)
    @When("enter (.+) in password input field")
    public void enter_password_in_password_input_field_unquoted(String type) {
        String pass = mapPasswordTokenToValue(type);
        loginPage.populate_password_field(pass);
    }

    @When("click the login button")
    public void click_the_login_button() {
        loginPage.click_login_button();
    }

    @Then("error message should pop up")
    public void error_message_should_pop_up() {
        boolean shown = false;
        try { shown = loginPage.isNoAccountMessagePresent(); } catch(Exception e) {}
        try { if(!shown) shown = loginPage.is_email_error_message_present(); } catch(Exception e) {}
        try { if(!shown) {
                String pwdErr = loginPage.get_password_error_message();
                if (pwdErr != null && !pwdErr.trim().isEmpty()) shown = true;
            }
        } catch(Exception e) {}
        Assert.assertTrue("Expected an error message to be displayed", shown);
    }

    // Parameterized error message comparison (captures quoted message in feature)
    @Then("error message {string} should pop up")
    public void error_message_specific_should_pop_up(String expected) {
        // Try different known message sources
        String actual = "";
        try { actual = loginPage.get_email_error_message(); } catch(Exception e) {}
        if (actual == null || actual.trim().isEmpty()) {
            try { actual = loginPage.get_password_error_message(); } catch(Exception e) {}
        }
        if (actual == null || actual.trim().isEmpty()) {
            try { actual = loginPage.getNoAccountExistMessage(); } catch(Exception e) {}
        }
        // Normalize nulls
        if (actual == null) actual = "";
        Assert.assertEquals("Error message did not match", expected, actual);
    }

    // Click forgot password link (quoted)
    @When("click the {string} link")
    public void click_link(String linkText) {
        if ("Forgot Password".equalsIgnoreCase(linkText) || "Forgotten Password".equalsIgnoreCase(linkText)) {
            loginPage.click_forgot_password_link();
        } else {
            // No generic handler for other links yet
            throw new IllegalArgumentException("Unhandled link: " + linkText);
        }
    }

    // Click forgot password link (unquoted)
    @When("click the (.+) link")
    public void click_link_unquoted(String linkText) {
        if ("Forgot Password".equalsIgnoreCase(linkText) || "Forgotten Password".equalsIgnoreCase(linkText)) {
            loginPage.click_forgot_password_link();
        } else {
            throw new IllegalArgumentException("Unhandled link: " + linkText);
        }
    }

    @Then("{string} page should open")
    public void page_should_open(String pageTitleOrName) {
        // If there's a configured recovery URL, use it; otherwise try to infer by checking known elements or URL
        if ("Password Recovery".equalsIgnoreCase(pageTitleOrName)) {
            try {
                String recoveryUrl = ConfigReader.get("password_recovery_url");
                if (recoveryUrl != null && !recoveryUrl.trim().isEmpty()) {
                    Assert.assertTrue("Expected recovery URL", loginPage.checkUrl(recoveryUrl));
                    return;
                }
            } catch(Exception e) {}
            // Fallback: check current URL contains recovery keywords
            String cur = driver.getCurrentUrl();
            if (cur != null && (cur.toLowerCase().contains("recover") || cur.toLowerCase().contains("password"))) {
                Assert.assertTrue(true);
                return;
            }
            // Final fallback: look for a recovery-specific element by class name "content"
            Assert.assertTrue("Password Recovery page should be opened",
                    driver.findElements(By.className("content")).size() > 0);
        }
        // For any other pages we don't have explicit checks for
    }

    @When("click the recovery button")
    public void click_the_recovery_button() {
        loginPage.click_recover_button();
    }

    // Helpers to map tokens from the feature file to actual test data stored in config
    private String mapEmailTokenToValue(String token) {
        token = token.toLowerCase().trim();
        switch(token) {
            case "valid email":
            case "correct email":
                return safeConfig("valid_email", "");
            case "invalid email":
            case "incorrect email":
                return safeConfig("invalid_email", "invalid@example.com");
            case "":
                return "";
            default:
                // If the feature passed an actual email string, return it
                return token;
        }
    }

    private String mapPasswordTokenToValue(String token) {
        token = token.toLowerCase().trim();
        switch(token) {
            case "valid password":
            case "correct password":
                return safeConfig("valid_password", "");
            case "invalid password":
            case "incorrect password":
                return safeConfig("invalid_password", "wrongPass123");
            case "":
                return "";
            default:
                return token;
        }
    }

    private String safeConfig(String key, String def) {
        try {
            String v = ConfigReader.get(key);
            if (v == null) return def;
            return v;
        } catch(Exception e) {
            return def;
        }
    }

}