package stepDefinitions;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import base.Base;
import org.apache.logging.log4j.Logger;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;
import pageobjects.PriceFilterPage;

public class AddtoCart extends Base {
	
	LoginPage loginpage=new LoginPage(getDriver());
	PriceFilterPage pricefilterpage=new PriceFilterPage(getDriver());
	String userFlower,userQuantity;
	private static final Logger logger=LogManager.getLogger(AddtoCart.class);

	
	public AddtoCart() {
		// TODO Auto-generated constructor stub
	}
	@Given("user is on the search page andclear filter is applied")
	public void user_is_on_the_search_page_andclear_filter_is_applied() {
		try
		{
		 Thread.sleep(3000); logger.debug("Reached method");
		  getDriver().get(this.getFramworkUrl()); logger.debug("Framework URL Launched");
		System.out.println("Reached Cart");
		Thread.sleep(3000);
		pricefilterpage.getClearFilter().click();
		Thread.sleep(3000);
		System.out.println("Clear Filter");
		logger.debug("clear filter is applied");
		}
		catch(Exception e)
		{
			logger.error("Exception Occured"+e.getMessage());
		}
		
	}
	@When("user search flower {string} amd quantity {string}")
	public void user_search_flower_amd_quantity(String flower, String quantity) {
	try {
		userFlower=flower;
		userQuantity=quantity;
		System.out.println("Reached method2"+flower);
		pricefilterpage.getSearchFlower().sendKeys(flower);
		Thread.sleep(3000);
		//getDriver().get(getFramworkUrl());
		JavascriptExecutor js = (JavascriptExecutor) getDriver();
		((JavascriptExecutor) getDriver())
        .executeScript("arguments[0].scrollIntoView({block:'center'});",pricefilterpage.getAddToCardBtn());


		for(int i=0;i<Integer.parseInt(quantity);i++)
		{
			pricefilterpage.getAddToCardBtn().click();
			Thread.sleep(3000);
		}
		js.executeScript("document.documentElement.scrollTop = 0;");
		Thread.sleep(3000);
		logger.debug("item addedto cart");
		Thread.sleep(3000);
	}
	catch(Exception e)
	{
		logger.error("Exception Occured"+e.getMessage());
	}	}
	@Then("validate correct item is added")
	public void validate_correct_item_is_added() {
		try{
		//	getDriver().get(getFramworkUrl());
			pricefilterpage.getCartBtn().click();
		Thread.sleep(3000);;
		String flower=pricefilterpage.getCartItemName().getText();
		System.out.println("Flower :"+flower);
		Assert.assertTrue(flower.equals(userFlower));
		logger.debug("correct item addedto cart");
		}
		catch(Exception e)
		{
			logger.error("Exception Occured"+e.getMessage());
		}
		
	}
	@Then("validate correct item quantity")
	public void validate_correct_item_quantity() {
		try
		{
			Thread.sleep(3000);
			String quantity=pricefilterpage.getItemQuantity().getText();
			quantity=quantity.replaceAll("x","");
			System.out.println(quantity);
			Assert.assertTrue(quantity.equals(userQuantity));
			logger.debug("correct item addedto cart");
			logger.debug("TestCase is passed");
		}
		catch(Exception e)
		{
			logger.error("Exception Occured"+e.getMessage());
		}
	}
}
