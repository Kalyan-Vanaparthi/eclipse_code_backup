package selenium_gridd;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class slenium_grid_demo {
	
	WebDriver driver;
	@Test
	public void open_accensportz() throws Exception {
		driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/");
		Thread.sleep(2000);
		Assert.assertEquals(driver.getTitle(), "accenSportz");
		System.out.println("its opning");
		
	}
	@Parameters("browser")
	@BeforeMethod
	public void setup(String browser) throws MalformedURLException {
		
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setBrowserName(browser);
		driver = new RemoteWebDriver(new URL("http://172.31.44.69:4444"), capabilities);
		
	}
	
	@AfterMethod
	public void tearDown() throws Exception {
		/*Thread.sleep(5000);
		driver.quit();
		*/
	}

}
