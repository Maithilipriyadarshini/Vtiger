package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

//Declaration
@FindBy(name="user_name")
private WebElement untbx;

@FindBy(name="user_password")
private WebElement pwtbx;

@FindBy(id="submitButton")
private WebElement lgbtn;

//initialization
public Loginpage(WebDriver d)
{
	PageFactory.initElements(d, this);
}

//Utilization
public WebElement getUntbx() {
	return untbx;
}

public WebElement getPwtbx() {
	return pwtbx;
}

public WebElement getLgbtn() {
	return lgbtn;
}

}
