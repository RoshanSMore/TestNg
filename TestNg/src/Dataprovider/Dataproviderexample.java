package Dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviderexample 
{
	WebDriver driver;//class variable
	@BeforeClass
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(dataProvider="dp")
	public void testLogin(String username,String password)
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	     driver.manage().window().maximize();
	     driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		    driver.findElement(By.xpath("//button[@type='submit']")).click();

	}
	
	@AfterClass
	public void teardown() throws InterruptedException
	{
		driver.close();
	}
	
	@DataProvider(name="dp")
	Object[][] logindata()
	{
		Object data[][]= {{"admin", "test"},
		                  {"Roshan","h1"},
		                  {"Admin" ,"admin123"}};
		return data;
		}
	}
	
	

