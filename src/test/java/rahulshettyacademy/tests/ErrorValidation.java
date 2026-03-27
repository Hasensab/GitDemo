package rahulshettyacademy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.PageObjects.CartPage;
import rahulshettyacademy.PageObjects.Checkoutpage;
import rahulshettyacademy.PageObjects.ConfirmationPage;
import rahulshettyacademy.PageObjects.LandingPage;
import rahulshettyacademy.PageObjects.ProductCataloue;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.reasources.RetryLevel;

public class ErrorValidation extends BaseTest{
	
	
	@Test(groups= {"ErrorValidation"},retryAnalyzer=RetryLevel.class)
	public void loginErrorValidation() throws IOException, InterruptedException {
		
		ErrorValidation ts=new ErrorValidation();
		String productName="ZARA COAT 3";
		String CountryName="india";
		//loginpage
		WebDriver d = ts.initializeDriver();
		LandingPage lp=new LandingPage(d);	
		lp.goTo();
		lp.loginApplication("dummy7995@rahulshettyacademy.com","Dummy@7995");
		Assert.assertEquals("Incorrect email or password.",lp.getErrorMessage());
	}
	
	@Test
	public void productErrorValidation() throws IOException, InterruptedException {
		ErrorValidation ts=new ErrorValidation();
		
		WebDriver d = ts.initializeDriver();
		
		LandingPage lp=new LandingPage(d);	
		lp.goTo();
		lp.loginApplication("dummy7995@rahulshettyacademy.com","Dummy@7995");
		String productName="ZARA COAT 3";
	
		
	
		//ProductCataloue page
		ProductCataloue pc=new ProductCataloue(d);
		List<WebElement> products=pc.getProductsList();
		pc.addProductToCart(productName);
		pc.goToCartpage();
		
	}

}
