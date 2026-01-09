package Listners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listnerexample  implements ITestListener{

	
	 public void onStart(ITestContext context) 
	  {
		 //only once before executing all the test methods 
		    
		 System.out.println("Test execution is started");
		  }
	 public  void onTestStart(ITestResult result) 
	 {
		// it will execute multiple times before executing  all the test method it will execute
		  System.out.println("test started");
      }

	 public void onTestSuccess(ITestResult result)
	 {
		   System.out.println("test passed");
     }
	 
	  public void onTestFailure(ITestResult result)
	  {
		   System.out.println("Test failed");
	  }
	  public void onTestSkipped(ITestResult result)
	  {
		    System.out.println("test skipped");
	  }

	  public void onFinish(ITestContext context)
	  {
		    System.out.println(" finish test");
		  }



	}

