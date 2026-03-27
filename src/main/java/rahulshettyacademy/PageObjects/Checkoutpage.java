package rahulshettyacademy.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponent.AbstractComponent;

public class Checkoutpage extends AbstractComponent {
	WebDriver driver;

	public Checkoutpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//action.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")),"india").build().perform();
	@FindBy(css="input[placeholder='Select Country']")
	WebElement country;
	
	//driver.findElement(By.cssSelector(".action__submit")).click();
	@FindBy(css=".action__submit")
	WebElement submit;
	//driver.findElement(By.cssSelector(".ta-item:last-child")).click();
	@FindBy(css=".ta-item:last-child")
	WebElement selectCountryName;
	
	By results=By.cssSelector(".ta-results");
	
	
	public void selectCountry(String CountryName) {
		Actions action=new Actions(driver);
		action.sendKeys(country,CountryName).build().perform();
		waitForElementAppear(results);
		 selectCountryName.click();
		
	}
	public void submitOrder() {
		submit.click();
	}

}
