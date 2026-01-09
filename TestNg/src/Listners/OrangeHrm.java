package Listners;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Listners.Listnerexample.class)
public class OrangeHrm 
{

	
	WebDriver driver;
	@BeforeClass
	public void setup() throws InterruptedException
	{
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		Thread.sleep(1000);
	}
		
	@Test(priority=1)
	public void logotest()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='company-branding']")));
        Boolean displayed=ele.isDisplayed();
	    Assert.assertEquals(displayed, true);
	}
	@Test(priority=2)
	public void testappurl()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrm.com/");
	}
	@Test(priority=3,dependsOnMethods = {"testappurl"})
	public void testhomepagetitle()
	{
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
		
	}
	@AfterClass
	public void close()
	{
		driver.close();
		
	}
	
	
}
