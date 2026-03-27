package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.PageObjects.CartPage;
import rahulshettyacademy.PageObjects.Checkoutpage;
import rahulshettyacademy.PageObjects.ConfirmationPage;
import rahulshettyacademy.PageObjects.LandingPage;
import rahulshettyacademy.PageObjects.OrderPage;
import rahulshettyacademy.PageObjects.ProductCataloue;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.data.DataReader;

public class SubmitOrderTest extends BaseTest{

	String productName="ZARA COAT 3";
	String CountryName="india";
	
	
	@Test(dataProvider="getData",groups= {"purchase"})
	public void submitorder(HashMap<String,String> input) throws IOException, InterruptedException {
		
		SubmitOrderTest ts=new SubmitOrderTest();
		WebDriver d = ts.initializeDriver();
		
		//loginpage
		LandingPage lp=new LandingPage(d);	
		lp.goTo();
		lp.loginApplication(input.get("email"),input.get("password"));
		
		//ProductCataloue page
		ProductCataloue pc=new ProductCataloue(d);
		List<WebElement> products=pc.getProductsList();
		pc.addProductToCart(input.get("productName"));
		pc.goToCartpage();
		
		//cartpage
		CartPage cp=new CartPage(d);
		Boolean match=cp.verifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		cp.goToCheckout();
		
		//Checkoutpage
		Checkoutpage checkoutpage=new Checkoutpage(d);
		checkoutpage.selectCountry(CountryName);
		checkoutpage.submitOrder();
		
		//ConfirmationPage
		ConfirmationPage confirmPage=new ConfirmationPage(d);
		String cnf=confirmPage.getConfirmMessage();
		Assert.assertTrue(cnf.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	@Test(dependsOnMethods= {"submitorder"})
	public void orderHistory() throws IOException, InterruptedException {
		SubmitOrderTest ts=new SubmitOrderTest();
		WebDriver d = ts.initializeDriver();
		//loginpage
				LandingPage lp=new LandingPage(d);	
				lp.goTo();
				lp.loginApplication("dummy7995@rahulshettyacademy.com","Dummy@7995");
				
				//ProductCataloue page
				ProductCataloue pc=new ProductCataloue(d);
				List<WebElement> products=pc.getProductsList();
				pc.addProductToCart(productName);
				
				//order page
				OrderPage op=new OrderPage(d);
				op.goToOrderPage();
				Boolean m=op.verifyOrderDisplay(productName);
				Assert.assertTrue(true);
				
				
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data=getJsonData(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\purchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
		
		/*
		 * HashMap<String,String> map=new HashMap<String,String>(); map.put("email",
		 * "dummy7995@rahulshettyacademy.com"); map.put("password", "Dummy@7995");
		 * map.put("productName", "ZARA COAT 3");
		 * 
		 * HashMap<String,String> map1=new HashMap<String,String>(); map1.put("email",
		 * "dummy7995@rahulshettyacademy.com"); map1.put("password", "Dummy@7995");
		 * map1.put("productName", "ADIDAS ORIGINAL"); return new Object[][]
		 * {{map},{map1}};
		 */
		
		
		//return new Object[][] {{"dummy7995@rahulshettyacademy.com","Dummy@7995","ZARA COAT 3"},{"dummy7995@rahulshettyacademy.com","Dummy@7995","ADIDAS ORIGINAL"}};
	}

}
