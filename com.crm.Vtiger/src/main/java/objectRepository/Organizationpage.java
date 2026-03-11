package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organizationpage {

@FindBy(xpath = "//img[@alt='Create Organization...']")
private WebElement plusicon;

@FindBy(name = "accountname")
private WebElement organizationname;

@FindBy(id="email1")
private WebElement email;

@FindBy(name = "industry")
private WebElement industrydrop;

@FindBy(name = "bill_street")
private WebElement billingaddress;

@FindBy(name = "ship_street")
private WebElement shippingaddress;

@FindBy(id = "bill_city")
private WebElement billingcity;

@FindBy(id="ship_city")
private WebElement shippingcity;

@FindBy(id = "bill_state")
private WebElement billingstate;

@FindBy(id = "ship_state")
private WebElement shippingstate;

@FindBy(id = "bill_country")
private WebElement billingcountry;

@FindBy(id = "ship_country")
private WebElement shippingcountry;

@FindBy(name = "description")
private WebElement description;

@FindBy(xpath = "//input[@value='  Cancel  ']")
private WebElement cancel;

@FindBy(xpath = "//input[@value='  Cancel  ']/preceding-sibling::input")
private WebElement save;

@FindBy(xpath = "//span[text()='Creating New Organization']")
private WebElement orgtext;

public Organizationpage(WebDriver d)
{
	PageFactory.initElements(d, this);
}

public WebElement getPlusicon() {
	return plusicon;
}
public WebElement getOrganizationname() {
	return organizationname;
}

public WebElement getEmail() {
	return email;
}

public WebElement getIndustrydrop() {
	return industrydrop;
}

public WebElement getBillingaddress() {
	return billingaddress;
}

public WebElement getShippingaddress() {
	return shippingaddress;
}

public WebElement getBillingcity() {
	return billingcity;
}

public WebElement getShippingcity() {
	return shippingcity;
}

public WebElement getBillingstate() {
	return billingstate;
}

public WebElement getShippingstate() {
	return shippingstate;
}

public WebElement getBillingcountry() {
	return billingcountry;
}

public WebElement getShippingcountry() {
	return shippingcountry;
}

public WebElement getCancel() {
	return cancel;
}

public WebElement getSave() {
	return save;
}

public WebElement getDescription() {
		return description;
	}
public WebElement getOrgtext() {
	return orgtext;
}

}
