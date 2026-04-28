package base;

import java.util.Properties;
import java.io.FileInputStream;
import org.openqa.selenium.WebDriver;

public class Base {

	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	public static WebDriver getDriver()
	{
		return driver.get();
	}
	public static void setDriver(WebDriver driver1)
	{
		 driver.set(driver1);
	}
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Base base=new Base();
		System.out.println(base.getUrl());

	}
public String getUrl() throws Exception
{
	Properties prop=new Properties();
	FileInputStream fis = new FileInputStream("C:\\Users\\user\\eclipse-ws\\FlightProject\\src\\main\\java\\data.properties");
	prop.load(fis);
	return prop.getProperty("url");
}
public String getFramworkUrl() throws Exception
{
	Properties prop=new Properties();
	FileInputStream fis = new FileInputStream("C:\\Users\\user\\eclipse-ws\\FlightProject\\src\\main\\java\\data.properties");
	prop.load(fis);
	return prop.getProperty("frameworkUrl");
}
public String getBrowser() throws Exception
{
	Properties prop=new Properties();
	FileInputStream fis = new FileInputStream("C:\\Users\\user\\eclipse-ws\\FlightProject\\src\\main\\java\\data.properties");
	prop.load(fis);
	return prop.getProperty("browser");
}
}
