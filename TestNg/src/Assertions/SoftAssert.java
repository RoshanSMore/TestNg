package Assertions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class SoftAssert {
	@Test
	public void  testverifytitle() {
		// TODO Auto-generated method stub
		{
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.google.com/");

			String expectedtitle="Hoogle";
			String actualtitle=driver.getTitle();
			SoftAssert s =new SoftAssert();
			s.assertEquals(actualtitle, expectedtitle);

		
			driver.close();
				
			}
	}

	private void assertEquals(String actualtitle, String expectedtitle) {
		// TODO Auto-generated method stub
		
	}

}
