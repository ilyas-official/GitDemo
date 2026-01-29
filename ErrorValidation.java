package MavenPractise;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import MavenPractise.TestComponents.Basetest;
import MavenPractise.TestComponents.Retry;

public class ErrorValidation extends Basetest {

	
	@Test	(retryAnalyzer = Retry.class)
	public void StandAloneTest()throws IOException 
	{
		String productname = "ZARA COAT 3";
				
		landingpage.Loginactions("vikramkkk@gmail.com","Vikraaam@1234" );
		
		AssertJUnit.assertEquals("Incorrect email fcgvg password.", landingpage.ErrorMessage());
		
			
		
	}

}
