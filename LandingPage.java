package MavenPractise.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import MavenPractise.PageObjects.ProductCatlouge;
import abstractComponent.ReusableComponent;

public class LandingPage extends ReusableComponent {

	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement Passwordele;
	
	@FindBy(id="login")
	WebElement login;
	
	@FindBy(xpath="//div[@id='toast-container']")
	WebElement Error;
	
	public ProductCatlouge Loginactions(String Email,String password)
	{
		System.out.println(Email);
		System.out.println(password);
		userEmail.sendKeys(Email);
		Passwordele.sendKeys(password);
		login.click();
		ProductCatlouge productcatlouge = new ProductCatlouge(driver);
		return productcatlouge;
		
	}
	
	public String ErrorMessage()
	{
		VisibilityOfWebElement(Error);
		return Error.getText();
	}
	
	public void Goto()
	{
		driver.get("https://rahulshettyacademy.com/client");	
	}
	
}
