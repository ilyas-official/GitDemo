package MavenPractise;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import MavenPractise.PageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CopyOfStandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		String productname = "ZARA COAT 3";
		
		driver.get("https://rahulshettyacademy.com/client");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		LandingPage landingpage = new LandingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("vikramk@gmail.com");
		
		driver.findElement(By.id("userPassword")).sendKeys("Vikram@1234");
		
		driver.findElement(By.id("login")).click();
		
		landingpage.Loginactions("vikramk@gmail.com","Vikram@1234" );
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List <WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		WebElement prod = products.stream().filter(s->s.findElement(By.tagName("b")).getText().equals(productname)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector("div button:last-of-type")).click();
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("toast-container")));
		
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating")))); // we are using invisiblity of because of the performance issues 
		
		
		driver.findElement(By.cssSelector("[routerlink *= 'cart']")).click();
		
		List<WebElement> cart = driver.findElements(By.cssSelector(".cartSection h3"));
		
		cart.stream().anyMatch(s->s.getText().equalsIgnoreCase(productname));
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		driver.findElement(By.cssSelector("div input[placeholder='Select Country']")).sendKeys("ind"); 
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results .ta-item")));
		
		List<WebElement> country = driver.findElements(By.cssSelector(".ta-results .ta-item"));
		
		
		
		// country.stream().filter(s->s.findElement(By.cssSelector("span")).getText().contains("India"));
		
		
		for(WebElement Countries:country)
		{
			if(Countries.getText().equalsIgnoreCase("india"))
			{
				Countries.click();
				break;
			}
		}
		
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("hero-primary")));
	}

}
