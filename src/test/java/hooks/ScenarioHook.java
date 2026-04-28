package hooks;

import java.io.ByteArrayInputStream;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class ScenarioHook extends Base  {
 RemoteWebDriver remotedriver;
 //System.out.println("java -jar src/main/resources/selenium-server-4.41.0.jar standalone");
 
	@Before
	public void setup() throws Exception {
		
		String browser=this.getBrowser();
if(browser.equals("chrome"))
{
	ChromeOptions options=new ChromeOptions();
	options.setCapability("platformName", "Windows");
	remotedriver=new RemoteWebDriver(new URL("http://localhost:4444"),options);
	// remotedriver=new RemoteWebDriver(new URL("http://192.168.20.3:4444"),options);

	 
	
}
else if(browser.equals("edge"))
{
	remotedriver=new EdgeDriver();
}
setDriver(remotedriver);
remotedriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("initialized");
	}
	@After
	public void tearDown(Scenario scenario)
	{
		if(!scenario.isFailed())
		{	
			byte[] screenshot=((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
			Allure.addAttachment("Screenshot",new ByteArrayInputStream(screenshot));
		}
		getDriver().quit();
					
	}

}
