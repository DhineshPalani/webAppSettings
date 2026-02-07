package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver _driver) {
		
		this.driver = _driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(xpath = "//input[@id='username']")
	WebElement usernameField;
	
	@FindBy(xpath = "//input[@id='password']")
	WebElement passwordField;
	
	@FindBy(xpath = "//button[@id='submit']")
	WebElement loginButton;
	
	
	public void setUsername(String username) {
		usernameField.sendKeys("student");
	}
	
	public void setPassword(String password) {
		passwordField.sendKeys("Password123");
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	
	
}
