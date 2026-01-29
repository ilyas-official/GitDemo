package MavenPractise.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.ReusableComponent;

public class ConfirmationPage extends ReusableComponent {
	
	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(css=".hero-primary")
	WebElement Text;
	
	public void checkout()
	{
		submit.click();	
	
	}
	
	public String confirmationText()
	{
		 return Text.getText();
		
	}
	
	
	

}
