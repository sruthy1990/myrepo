package pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.Base;

public class PriceFilterPage extends Base {
	WebDriver driver;
	
	By frameworkTab=By.xpath("//button[text()='Framework']");
	By searchFlower=By.xpath("//input[@placeholder='Search Flowers...']");
	By inputSearch=By.xpath("//input[@data-testid='search-input']");
	By  inStock=By.xpath("//input[@type='checkbox']");
	By clearFilter=By.xpath("//button[text()='Clear Filters']");
	By filterPrice=By.tagName("select");
	By sortPrice=By.xpath("//select[option[text()='Sort by Price']]");
	By itemCard=By.xpath("//div[starts-with(@data-testid,'flower-card-')]");
	By addToCardBtn=By.xpath("//button[text()='Add to Cart']");
	By cartBtn=By.xpath("//*[@data-testid='toggle-cart']");
	By  itemName=By.xpath("//h3[starts-with(@data-testid,'flower-name-')]");
	By cartItemName=By.xpath("//p[@class='font-semibold']");
	By itemQuantity=By.className("text-gray-600");
	
	
	public WebElement getFrameworkTab() {
		return this.driver.findElement(frameworkTab);
	}
	
	public WebElement getSearchFlower() {
		return this.driver.findElement(searchFlower);
	}
	
	public WebElement getInStock() {
		return this.driver.findElement(inStock);
	}
	
	public WebElement getClearFilter() {
		return this.driver.findElement(clearFilter);
	}
	
	public WebElement getFilterPrice() {
		return this.driver.findElement(filterPrice);
	}
	
	public WebElement getSortPrice() {
		return this.driver.findElement(sortPrice);
	}
	
	public List<WebElement> getItemCard() {
		return this.driver.findElements(itemCard);
	}
	
	public WebElement getAddToCardBtn() {
		return this.driver.findElement(addToCardBtn);
	}
	
	public WebElement getCartBtn() {
		return this.driver.findElement(cartBtn);
	}
	
	public WebElement getItemName() {
		return this.driver.findElement(itemName);
	}
	
	public WebElement getCartItemName() {
		return this.driver.findElement(cartItemName);
	}
	
	public WebElement getItemQuantity() {
		return this.driver.findElement(itemQuantity);
	}
	
	public PriceFilterPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
}
