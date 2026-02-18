package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {
       WebDriver driver;
       
       //constructor
       public LoginPage(WebDriver driver) {
     	 super(driver);
       }
       
       //locators
       @FindBy(id="input-email")
       WebElement email_input_field;
       
       @FindBy(id="input-password")
       WebElement password_input_field;
       
       @FindBy(className="password-eye")
       WebElement password_eye_icon;
       
       @FindBy(id="RememberMe")
       WebElement remember_me_checkbox;
       
       @FindBy(linkText="Forgotten Password")
       WebElement forgot_password_link;
       
       @FindBy(xpath="//button[text()='Log in']")
       WebElement login_button;
       
       @FindBy(xpath="//button[text()='Recover']")
       WebElement password_recover_button;
       
       @FindBy(css="#Email-error")
       WebElement email_error_message;
       
       @FindBy(className="message-error.validation-summary-errors")
       WebElement password_error_message;
       
       @FindBy(className="message-error.validation-summary-errors")
       WebElement no_account_exist_message;
       
       @FindBy(linkText="My account")
       WebElement MyAccout_link;
       
       @FindBy(className="content")
       WebElement recovery_message;
     
     
       
       //Actions
       public void do_login(String email,String password)  {
    	       	   populate_email_field(email);
		       	   populate_password_field(password);
		       	   login_button.click();
       }       
       public void populate_email_field(String email) {
    	   email_input_field.clear();
    	   email_input_field.sendKeys(email);
       }
       public void populate_password_field(String pass) {
    	   password_input_field.clear();
    	   password_input_field.sendKeys(pass);
       }
       public void click_login_button() {
    	   login_button.click();
       }
       public boolean isLoginSuccessful() {
    	   return waitForVisibility(MyAccout_link).isDisplayed();  
       }   
       public boolean isLoginButtonDisplayed() {
    	   return waitForVisibility(login_button).isDisplayed();
       }
       public boolean isEmailInputFieldPresent(){
    	   return  waitForVisibility(email_input_field).isDisplayed() && waitForVisibility(password_input_field).isDisplayed();
       }
       public boolean isPasswordInputFieldPresent(){
    	   return  waitForVisibility(password_input_field).isDisplayed();
       }
       public void click_recover_button() {
    	   wait.until(ExpectedConditions.elementToBeClickable(password_recover_button)).click();
       }
       public void click_eye_icon() {
    	   password_eye_icon.click();
       }
       public void toggle_remember_me_checkbox() {
    	   remember_me_checkbox.click();
       }
       public String get_email_error_message() {
    	    return waitForVisibility(email_error_message).getText();
   	    }
       public String get_password_error_message() {
   	    	return waitForVisibility(password_error_message).getText();
  	    }
       public boolean isRememberMePresent() {
    	    return waitForVisibility(remember_me_checkbox).isDisplayed();
       }
       public boolean is_remember_me_checked() {
    	   return remember_me_checkbox.isSelected();
       }
       public void click_forgot_password_link() {
    	   forgot_password_link.click();
       }
       public boolean is_email_error_message_present() {
    	   return waitForVisibility(email_error_message).isDisplayed();
       }
       public WebElement get_password_field() {
    	   return password_input_field;
       }
       public boolean isForgotPasswordLinkPresent() {
    	   return waitForVisibility(forgot_password_link).isDisplayed();
       }
       public boolean isNoAccountMessagePresent() {
    	   return waitForVisibility(no_account_exist_message).isDisplayed();
       }
       public String getNoAccountExistMessage() {
    	   return waitForVisibility(no_account_exist_message).getText();
       }
       public boolean checkUrl(String url) {
    	   return wait.until(ExpectedConditions.urlToBe(url));
       }
       public void clearEmail() {
    	   waitForVisibility(email_input_field).clear();
       }
       
    
       

}
