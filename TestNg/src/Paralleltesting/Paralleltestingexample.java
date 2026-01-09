package Paralleltesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Paralleltestingexample
{
	WebDriver driver;
	@Parameters({"browser"})
	@BeforeClass
	public void setup(String br) throws InterruptedException
	{
		switch(br)
		{
		case "Chrome": driver=new ChromeDriver();
		break;
		case "edge"  : driver=new EdgeDriver();
		break;
		case "firefox": driver=new FirefoxDriver();
		break;
		default :System.out.println("Invalid browser");
		return;
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
       driver.manage().window().maximize();
       Thread.sleep(1000);
      
	}
	@Test(priority=1)
	public void Testlogo()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='company-branding']")));
        Boolean displayed=ele.isDisplayed();
	    Assert.assertEquals(displayed, true);
	}
	@Test(priority=2)
	public void Testtitle()
	{
	    String title=driver.getTitle();	
	    System.out.println(title);
	}
	@Test(priority=3)
	public void taredown()
	{
		driver.close();
	}
	

}
