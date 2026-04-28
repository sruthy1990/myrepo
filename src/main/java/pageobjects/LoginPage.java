package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.Base;

public class LoginPage extends Base {

	WebDriver driver;
	By signUpSignIn=By.xpath("//button[text()='Sign In / Sign Up']");
	By login=By.xpath("//button[text()='Login']");
	By emailId=By.id("input-Email");
	By password=By.id("input-Password");
	By signin=By.xpath("//button[text()='Sign in']");
	By logintext=By.xpath("(div[@class='relative])[3]");
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public WebElement getLogintext() {
		return this.driver.findElement(logintext);
	}
	public WebElement getSignUpSignIn() {
		return this.driver.findElement(signUpSignIn);
	}
	
	public WebElement getLogin() {
		return this.driver.findElement(login);
	}
	
	public WebElement getEmailId() {
		return this.driver.findElement(emailId);
	}
	
	public WebElement getPassword() {
		return this.driver.findElement(password);
	}
	
	public WebElement getSignin() {
		return this.driver.findElement(signin);
	}
	
	
}
