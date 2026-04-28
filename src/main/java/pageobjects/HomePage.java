package pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.Base;

public class HomePage extends Base {

	WebDriver driver;
	// By closepopup=By.xpath("//span[@class='commonModal__close']");
	By onewaytrip = By.xpath("//div[@data-testid='one-way-radio-button']");
	By fromPlace = By.xpath("//div[@data-testid='to-testID-origin']/div[1]");
	By toPlace = By.xpath("//div[@data-testid='to-testID-destination']/div[1]");
	By pass_dropdown = By.xpath("//div[text()='1 Adult']");
	By adult_count = By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']");
	By child_count = By.xpath("//div[@data-testid='Children-testID-plus-one-cta']");
	By infant_count = By.xpath("//div[@data-testid='Infant-testID-plus-one-cta']");
	By searchBtn = By.xpath("//div[text()='Search Flight']");
	By done = By.xpath("//div[@data-testid='home-page-travellers-done-cta']");
	By search = By.xpath("//p[@data-cy='submit']");
	By fromLocation = By.xpath("//div[text()='Mumbai']");
	By toLocation = By.xpath("//div[text()='Bengaluru']");
	By depDate = By.xpath("//div[@data-testid='departure-date-dropdown-label-test-id']");
	By nextCalendar = By.xpath("//button[.//svg and not(contains(@class,'prev'))][last()]");
	By flightpath = By.xpath("//*[@id=\"main-container\"]/div/div[1]/div[5]/div/div/div[1]/div[2]/div");
	By flightprice = By.xpath("//*[@id='total-price']/div[2]");
	By spicesaver_price = By.xpath("//*[@id='fare-bundle-val']/div[1]/div/div/div/div[2]");
	By spiceflex_price = By.xpath("//*[@id='fare-bundle-val']/div[2]/div/div/div/div[2]");
	By spicemax_price = By.xpath("//*[@id='fare-bundle-val']/div[3]/div/div/div/div[2]");
	By origin=By.xpath("//div[@data-testid='to-testID-origin']//div/input[@type='text']");
	By destination=By.xpath("//div[@data-testid='to-testID-destination']//div/input[@type='text']");
	By flightsearch=By.xpath("//div[@data-testid='home-page-flight-cta']");
	By stayconnected=By.xpath("//button[text()='Stay Connected']");
	By welcome_text=By.xpath("//*[@id=\"main-container\"]/div/div[1]/div[3]/div[2]/div[1]/div[1]/div/div[1]");
	By traveldetails=By.xpath("//*[@id=\"list-results-section-0\"]/div[1]/div[1]/div");
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	public WebElement getTraveldetails() {
		return this.driver.findElement(traveldetails);
	}
	public WebElement getwelcome_text() {
		return this.driver.findElement(welcome_text);
	}
	
	public WebElement getStayconnected() {
		return this.driver.findElement(stayconnected);
	} 
	public WebElement getFlightsearch() {
		return this.driver.findElement(search);
	} 
	public WebElement getOrigin() {
		return this.driver.findElement(origin);
	} 
	public WebElement getDestination() {
		return this.driver.findElement(destination);
	} 

	
	public List<WebElement> getSpicesaver_price() {
		return this.driver.findElements(spicesaver_price);
	}

	public List<WebElement> getSpiceflex_price() {
		return this.driver.findElements(spiceflex_price);
	}

	public List<WebElement> getSpicemax_price() {
		return this.driver.findElements(spicemax_price);
	}

	public WebElement getflightpath() {
		return this.driver.findElement(flightpath);
	}

	public WebElement getflightprice() {
		return this.driver.findElement(flightprice);
	}

	public WebElement getadult_count() {
		return this.driver.findElement(adult_count);
	}

	public WebElement getDone() {
		return this.driver.findElement(done);
	}

	public WebElement getPass_dropdown() {
		return this.driver.findElement(pass_dropdown);
	}

	public WebElement getnextCalendar() {
		return this.driver.findElement(nextCalendar);
	}

	public WebElement getToLocation() {
		return this.driver.findElement(toLocation);
	}

	public WebElement getFromLocation() {
		return this.driver.findElement(fromLocation);
	}

	public WebElement getOnewaytrip() {
		return this.driver.findElement(onewaytrip);
	}

	public WebElement getFromPlace() {
		return this.driver.findElement(fromPlace);
	}

	public WebElement getToPlace() {
		return this.driver.findElement(toPlace);
	}

	public WebElement getSearch() {
		return this.driver.findElement(flightsearch);
	}
}
