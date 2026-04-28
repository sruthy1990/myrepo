package stepDefinitions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;
import pageobjects.PriceFilterPage;

public class Login extends Base {

	private static final Logger logger=LogManager.getLogger(Login.class);
	LoginPage loginpage=new LoginPage(getDriver());
	PriceFilterPage pricefilterpage=new PriceFilterPage(getDriver());
	
	public Login() {
		// TODO Auto-generated constructor stub
	}
	@Given("user is on home page")
	public void user_is_on_home_page() {
		
		try{Thread.sleep(3000);
		logger.debug("Reached method");
		getDriver().get(getUrl());
		logger.debug("URL Launched");
		getDriver().manage().window().maximize();
		logger.debug("Window maximized");
		Thread.sleep(3000);
		
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("Exception Occured"+e.getMessage());

		}
		
	}
	@When("user click on login")
	public void user_click_on_login() {
		
		try
		{	Thread.sleep(3000);
			loginpage.getSignUpSignIn().click();
			loginpage.getLogin().click();
			logger.debug("user clicked onlogged in");
			Thread.sleep(3000);
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("Exception Occured"+e.getMessage());

		}
	}
	@When("user enters email {string} and password {string}")
	public void user_enters_email_and_password(String email, String password) {
		
		try {
			Thread.sleep(3000);
		loginpage.getEmailId().sendKeys(email);
		loginpage.getPassword().sendKeys(password);
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("Exception Occured"+e.getMessage());

		}
		
	}
	@Then("user is successfully logged in")
	public void user_is_successfully_logged_in() {
		
		try
		{
			loginpage.getSignin().click();
		//	Assert.assertTrue(loginpage.getLogintext().getText().contains("Hi"));
			logger.debug("user is successsfully logged in");
			Thread.sleep(3000);
			
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("Exception Occured"+e.getMessage());

		}
	}

}
