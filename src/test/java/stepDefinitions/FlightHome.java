package stepDefinitions;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.HomePage;
import pageobjects.LoginPage;

public class FlightHome extends Base {

	private static final Logger logger = LogManager.getLogger(Login.class);
	HomePage home = new HomePage(getDriver());
	

	@Given("user is on flight home page and close popup")
	public void user_is_on_flight_home_page_and_close_popup() throws Exception {
		
			Thread.sleep(3000);
		logger.debug("Reached method");
		getDriver().get(getUrl());
		logger.debug("URL Launched");
		getDriver().manage().window().maximize();
		logger.debug("Window maximized");
		Thread.sleep(3000);
		Assert.assertEquals("Welcome aboard",home.getwelcome_text().getText());
		home.getOnewaytrip().click();
		//  //a[@value='MAA']  - Xpath for chennai
		//  //a[@value='BLR']
		Assert.assertTrue(home.getOnewaytrip().isEnabled());
		
		}
		//home.getToLocation().click();
		//getDriver().findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		//home.getFromPlace().sendKeys("Kochi");}
		//getDriver().findElement(By.xpath("//a[@value='BLR']")).click();

		


		//driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();

		//getDriver().findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();

		//getDriver().findElement(By.cssSelector(".ui-state-default.ui-state-highlight.ui-state-active")).click();
		

		/*Select dropdown=new Select(driver.findElement(By.xpath(".//*[@id='ctl00_mainContent_ddl_Adult']")));

		dropdown.selectByIndex(4);

		dropdown.selectByVisibleText("9 Adults");

		dropdown.selectByValue("8");*/





	@When("user selects From and To places")
	public void user_selects_from_and_to_places() throws InterruptedException {
		
		home.getFromPlace().click();
		home.getFromLocation().click();
		logger.debug("Origin Selected");
		home.getToPlace().click();
		Thread.sleep(3000);
		home.getToLocation().click();
		logger.debug("destination selected");
		Thread.sleep(2000);
	}
	
	@When("user enters departure date {string}")
	public void user_enters_departure_date(String depdate) throws InterruptedException {
		
		try {
		    home.getStayconnected().click();
		} catch (Exception e) {}
	    String dep_bookdate = depdate.split(" ")[0];
	    String dep_bookmonth = depdate.split(" ")[1];
	    String dep_bookyear = depdate.split(" ")[2];
	    JavascriptExecutor js = (JavascriptExecutor) getDriver();
		js.executeScript("window.scrollBy(0, 200);");
	     WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
	     
	     String xpath = String.format(
  	            "//div[@data-testid='undefined-month-%s-%s']//div[@data-testid='undefined-calendar-day-%s']",
  	            dep_bookmonth, dep_bookyear, dep_bookdate);

  	   
  	        WebElement date = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
  	        date.click();
  	      logger.debug("date clicked");
  	        System.out.println("date clicked");
  	        
  	        Assert.assertTrue(getDriver().findElement(By.xpath("//*[@id=\"main-container\"]/div/div[1]/div[3]/div[2]/div[4]/div/div/div[1]/div[2]")).isDisplayed());
		/*while (true) {
	    	
		      String currentmonthyear =getDriver().findElement(By.xpath("((//div[starts-with(@data-testid,'undefined-month-')])[1]/div)[1]")).getText().trim();
		        String currentmonth = currentmonthyear.split(" ")[0];
		        String currentyear = currentmonthyear.split(" ")[1];
		        System.out.println("uImonth"+currentmonth);
				System.out.println("uiyear"+currentyear);
				Thread.sleep(5000);
		        if (currentmonth.equals(dep_bookmonth) && currentyear.equals(dep_bookyear)) {
		        	
		        	break;
		        }
		        
		     // 1. Locate the Next Button using your working XPath
		    	Thread.sleep(5000);
		
		        WebElement nextBtn = getDriver().findElement(By.xpath("(//*[local-name()='path' and contains(@d,'M20.586')])[1]/ancestor::div[1]"));
		        
		        // 2. Use JavaScript to click it (this ignores the "intercepted" circle issue)
		        nextBtn = wait.until(ExpectedConditions.elementToBeClickable( By.
						  xpath("(//*[local-name()='path' and contains(@d,'M20.586')])[1]/ancestor::div[1]"
						  )));
		        js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click', {view: window, bubbles: true, cancelable: true}));", nextBtn);*/
				
				  
					/*
					 * nextBtn = wait.until(ExpectedConditions.elementToBeClickable( By.
					 * xpath("(//*[local-name()='svg']/*[local-name()='g']/*[local-name()='path' and contains(@d, 'M20.586')])[1]"
					 * )));
					 */
		        
		    
	   
	    // Ensure correct window
	    for (String handle : getDriver().getWindowHandles()) {
	        getDriver().switchTo().window(handle);
	    }}
		
	
	
		@When("user clicks on search button")
	public void user_clicks_on_search_button() throws InterruptedException {
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
			 wait.until(
					    ExpectedConditions.elementToBeClickable(home.getPass_dropdown()));
			 Thread.sleep(3000)	;
			 home.getPass_dropdown().click();
			wait.until(
				    ExpectedConditions.elementToBeClickable(home.getadult_count()));
			 Thread.sleep(3000)	;
			home.getadult_count().click();
			 Thread.sleep(3000)	;
			home.getDone().click();
			 Thread.sleep(5000)	;
			//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("overlay")));

		 wait.until(
				    ExpectedConditions.elementToBeClickable(home.getSearch())
				);
		//	searchBtn.click();			
			home.getSearch().click();
			//Assert.assertTrue(home.getTraveldetails().isDisplayed());
	}

	@Then("verify search result is displayed")
	public void verify_search_result_is_displayed() throws InterruptedException {
		
	
		Thread.sleep(3000);
		System.out.println("Flight path details"+home.getflightpath().getText());
		Thread.sleep(5000);
		System.out.println("Flight price details"+home.getflightprice().getText());

	}
	
	@When("user selects places From {string} and To {string}")
	public void user_selects_places_from_and_to(String origin, String dest) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		Thread.sleep(3000);
		home.getFromPlace().click();
		Thread.sleep(3000);
	  home.getOrigin().sendKeys(origin);
	  logger.debug("Origin Selected");;
		Thread.sleep(3000);
		home.getToPlace().click();
		Thread.sleep(3000);
	  home.getDestination().sendKeys(dest);
	  logger.debug("Destinaton Selected");
	  Thread.sleep(3000);
	  
	}
	
	@Then("verify compare fares")
	public void verify_compare_fares() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		
		Thread.sleep(5000);
		List<WebElement> spicesaver_price=home.getSpicesaver_price();
	    System.out.println("Spice Saver Price");
	    for (WebElement price : spicesaver_price) {
	        System.out.println(price.getText());
	    }
	    List<WebElement> spiceflex_price=home.getSpiceflex_price();
	    System.out.println("Spice Flex Price");
	    for (WebElement price : spiceflex_price) {
	        System.out.println(price.getText());
	    }
	    List<WebElement> spicemax_price=home.getSpicemax_price();
	    System.out.println("Spice MAx Price");
	    for (WebElement price : spicemax_price) {
	        System.out.println(price.getText());
	    }

	}
}
