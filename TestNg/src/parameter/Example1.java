package parameter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Example1

{
	
	WebDriver driver;
	@Parameters({"Browser"})
	@BeforeMethod
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("Firefox"))
		{
		driver=new FirefoxDriver();
		System.out.println("firefox is opened");
	   }
		else
	   {
		driver=new ChromeDriver();
		System.out.println("chromedriver is opened");
		
	   }
		
		
	}
	
	@Parameters({"URL"})
	@Test(priority = 1)
	public void geturl(String url)
	{
		driver.get(url);
	}
	@Test(priority=2)
	public void gettitle()
	{
		String title=driver.getTitle();
		System.out.println("title of web page is "+ title);
	}
	
	@AfterMethod
	public void close()
	{
		driver.close();
		System.out.println("website id closed");
	}

}
