package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactpage {

	@FindBy(name = "salutationtype")
	private WebElement namedropdown;
	
	@FindBy(name = "firstname")
	private WebElement Firstname;
	
	@FindBy(name = "lastname")
	private WebElement lastname;
	
	@FindBy(id = "mobile")
	private WebElement mobile;
	
	public Contactpage(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}
	

	public WebElement getNamedropdown() {
		return namedropdown;
	}

	public WebElement getFirstname() {
		return Firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getMobile() {
		return mobile;
	}

}
