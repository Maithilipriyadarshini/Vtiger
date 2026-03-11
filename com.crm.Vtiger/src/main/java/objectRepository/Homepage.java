package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {


	//Declaration
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileelement;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;
	
	@FindBy(linkText = "Calendar")
	private WebElement calenderlink;
	
	@FindBy(linkText = "Leads")
	private WebElement Leadslink; 
	
	@FindBy(linkText = "Organizations")
	private WebElement Organizationslink;
	
	@FindBy(linkText = "Contacts")
	private WebElement Contactslink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement Opportunitieslink;
	
	@FindBy(linkText = "Products")
	private WebElement Productslink;
	
	@FindBy(linkText = "Documents")
	private WebElement Documentslink;
	
	@FindBy(linkText = "Email")
	private WebElement Emaillink;
	
	@FindBy(linkText = "Trouble Tickets")
	private WebElement TroubleTicketslink;
	
	@FindBy(linkText = "Dashboard")
	private WebElement Dashboardlink;
	
	@FindBy(linkText = "More")
	private WebElement Morelink;
	
	//initialization
	public Homepage(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}
	
	//utilization
	public WebElement getProfileelement() {
		return profileelement;
	}

	public WebElement getSignout() {
		return signout;
	}
	public WebElement getCalenderlink() {
		return calenderlink;
	}

	public WebElement getLeadslink() {
		return Leadslink;
	}

	public WebElement getOrganizationslink() {
		return Organizationslink;
	}

	public WebElement getContactslink() {
		return Contactslink;
	}

	public WebElement getOpportunitieslink() {
		return Opportunitieslink;
	}

	public WebElement getProductslink() {
		return Productslink;
	}

	public WebElement getDocumentslink() {
		return Documentslink;
	}

	public WebElement getEmaillink() {
		return Emaillink;
	}

	public WebElement getTroubleTicketslink() {
		return TroubleTicketslink;
	}

	public WebElement getDashboardlink() {
		return Dashboardlink;
	}

	public WebElement getMorelink() {
		return Morelink;
	}
	
	
	
}
