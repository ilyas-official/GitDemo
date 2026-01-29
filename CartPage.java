package MavenPractise.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.ReusableComponent;

public class CartPage extends ReusableComponent {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css =".cartSection h3")
	List<WebElement> name;
	
	@FindBy(css=".totalRow button")
	WebElement checkout;
	
	@FindBy(css= "div input[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(css= ".ta-results .ta-item")
	List <WebElement> countriesList;
	
	public ConfirmationPage CartNavigations(String productname,String CountryName)
	{
		name.stream().anyMatch(s->s.getText().equalsIgnoreCase(productname));
		checkout.click();
		country.sendKeys(CountryName);
		
		for(WebElement Countries:countriesList)
		{
			if(Countries.getText().equalsIgnoreCase("india"))
			{
				Countries.click();
				break;
			}
		}
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		
		return confirmationPage;
		
	}
	
	

}
