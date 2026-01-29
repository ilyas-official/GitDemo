package MavenPractise.TestComponents;

import java.io.File;
import java.io.FileInputStream;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import MavenPractise.PageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {
	
	public WebDriver driver;
	public LandingPage landingpage;
	
	
	public WebDriver initializeBrowser() throws IOException
	{
		Properties pro = new Properties();
		FileInputStream fis = new FileInputStream( System.getProperty("user.dir")+"//src//main//java//MavenPractise//resources//GlobalData.properties");
		pro.load(fis);
		String Browsername = pro.getProperty("browser");
		
		
		if (Browsername.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			 driver = new ChromeDriver();
		}
		
		else if(Browsername.equalsIgnoreCase("Edge"))
		{
			//provide edge path
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
		 
	
	}
	
	public List<HashMap<String, String>> DataToMap() throws IOException
	{
		// Read json to string 
		String JsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//MavenPractise//data//PurchaseOrder.json"));
		
		//String to Hashmap we need jacksondata bind
		
		ObjectMapper mapper = new ObjectMapper();
		
		List<HashMap<String,String>> data = mapper.readValue(JsonContent,new TypeReference<List<HashMap<String,String>>>(){});
		
		return data;
	}
	
	public List<HashMap<String, String>> DataToMap(String Filepath) throws IOException
	{
		// Read json to string 
		
		String JsonContent = FileUtils.readFileToString(new File(Filepath),StandardCharsets.UTF_8);
		
		//String to Hashmap we need jacksondata bind
		
		ObjectMapper mapper = new ObjectMapper();
		
		List<HashMap<String,String>> data = mapper.readValue(JsonContent,new TypeReference<List<HashMap<String,String>>>(){});
		
		return data;
	}
	
	
	public String getscreenshot(String testcase, WebDriver driver) throws IOException
	{
		// Casting the driver with the screenshot object
		TakesScreenshot ts = (TakesScreenshot)driver;
		//Storing the screenshot in the source area as a type of filr
		File source = ts.getScreenshotAs(OutputType.FILE);
		//Setting the destination path by using the file object as it will only accept the file object not the destination easily
		File file = new File(System.getProperty("user.dir") + "//reports//" + testcase + ".png");
		//Giving the detail to cpy the file from source to destination
		FileUtils.copyFile(source, file);
		//retruning the destination area
		return System.getProperty("user.dir") + "//reports//" + testcase + ".png";

	}
	
	@BeforeMethod(alwaysRun=true)
	
	public LandingPage Launchpplication() throws IOException
	{
		driver = initializeBrowser();
		landingpage = new LandingPage(driver);
		landingpage.Goto();
		return landingpage;
	}
	
	@AfterMethod(alwaysRun=true)
	
	public void Teardown()
	{
		driver.quit();
	}
	
	


}
