package stepDefinitions;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;
import pageobjects.PriceFilterPage;

public class FilterByPrice extends Base{

	private static final Logger logger=LogManager.getLogger(FilterByPrice.class);
	LoginPage loginpage=new LoginPage(getDriver());
	PriceFilterPage pricefilterpage=new PriceFilterPage(getDriver());
	WebElement filterByPrice;
	String inputRange;
	List<WebElement> flowerList=new ArrayList<>();
	//WebDriver driver=new ChromeDriver();



@Given("user is on search screen")
public void user_is_on_search_screen() {
    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();
	try {
		
		  Thread.sleep(3000); logger.debug("Reached method");
		  getDriver().get(this.getFramworkUrl()); logger.debug("Framework URL Launched");
		  //getDriver().manage().window().maximize(); logger.debug("Window maximized");
		  Thread.sleep(3000);
		  pricefilterpage.getInStock().click();
		 
		//pricefilterpage.getFrameworkTab();
		
	}  catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		logger.error("Exception Occured"+e.getMessage());

	}
	
	
}
@When("dropdown Filter by price is clicked")
public void dropdown_filter_by_price_is_clicked() {
    // Write code here that turns the phrase above into concrete actions
	try
	{
		
		Thread.sleep(3000);
		filterByPrice=pricefilterpage.getFilterPrice();
	}
catch(Exception e) 
	{
	logger.error("Exception Occured"+e.getMessage());
	
}
	
    //throw new io.cucumber.java.PendingException();
}
@When("Range {string} is selected")
public void range_is_selected(String range) {
  try
  {
	  inputRange =range;
   Select selectFilter=new Select(filterByPrice);
   selectFilter.selectByContainsVisibleText(inputRange);
   Thread.sleep(3000);
   flowerList=pricefilterpage.getItemCard();
   System.out.println("Size :"+flowerList.size());
  }
  catch(Exception e) 
	{
	logger.error("Exception Occured"+e.getMessage());
	
}
}
@Then("price is validated")
public void price_is_validated() 
{
	try
	{
		for(int i=1;i<=flowerList.size();i++)
		{
			String text=getDriver().findElement(By.xpath("//p[contains(@data-testid,'flower-price')]")).getText();
			text=text.replaceAll("[^0-9]","");
			System.out.println(text);
			//addassertion
			if(inputRange.equals("Below 60")&& !text.isEmpty())
				{
				int value=Integer.parseInt(text);
				Assert.assertTrue(value>60,"Value is not lessthan 60");
			}
			else if(inputRange.equals("60-70")&& !text.isEmpty())
			{
				int value=Integer.parseInt(text);
				Assert.assertTrue(value>=60,"Value is not less than 60");
				Assert.assertTrue(value<=70,"Value is not greater than 60");

			}
			else if(inputRange.equals("Above 70")&& !text.isEmpty())
			{
				int value=Integer.parseInt(text);
				Assert.assertTrue(value>70,"Value is not greater than 60");

			}
			logger.debug("Working fine");
		}}
		catch(Exception e) 
		{
			logger.debug("Exceptionoccured"+e.getMessage());
			
			
		}
	}
}




