package Assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {


		// TODO Auto-generated method stub
WebDriver driver;
		@Test
		public void test()
		{
			 driver=new ChromeDriver();
			   driver.manage().window().maximize();
			   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");  
		        String Actualtitle="OrangeHRM";
			   String expectedtitle= driver.getTitle();
		      Assert.assertEquals(Actualtitle, expectedtitle);
		      driver.quit();
	}

}
