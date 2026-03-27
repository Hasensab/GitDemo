package rahulshettyacademy.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// WebElement userName=driver.findElement(By.id("userEmail"));
	// we can simplyfy above webelement below using pageFactory

	// useremailid
	@FindBy(id = "userEmail")
	WebElement userEmail;
	// password
	@FindBy(id = "userPassword")
	WebElement password;
	// login button
	@FindBy(id = "login")
	WebElement loginButton;
	//loginerror
	@FindBy(css = "[class*='flyInOut']")
	WebElement loginError;
	
	public void loginApplication(String useremail,String userpassword) {
		userEmail.sendKeys(useremail);
		password.sendKeys(userpassword);
		loginButton.click();
	}
	
	
	public String getErrorMessage() {
		waitForElementAppear(loginError);
		String er=loginError.getText();
		return er;
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

}
