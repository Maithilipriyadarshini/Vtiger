package com.crm.Vtiger.Organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Vtiger.Genericlibrary.Baseclass;
import com.crm.Vtiger.Genericlibrary.Fileutility;
import com.crm.Vtiger.Genericlibrary.ListnerImplementation;
import com.crm.Vtiger.Genericlibrary.Seleniumutility;

import objectRepository.Homepage;
import objectRepository.Organizationpage;
@Listeners(ListnerImplementation.class)
public class Organization extends Baseclass {
@Test
public void organization() throws EncryptedDocumentException, IOException
{
	Homepage hp= new Homepage(d);
	hp.getOrganizationslink().click();
	Organizationpage op= new Organizationpage(d);
	op.getPlusicon().click();
	Fileutility f= new Fileutility();
	Seleniumutility s= new Seleniumutility();
	String Expected = "Creating New Organization";
	String Actual = op.getOrgtext().getText();
	s.softassert(Actual, Expected);
	String name = f.readDataFromexcel("OrganizationData", 1, 1);
	op.getOrganizationname().sendKeys(name);
	String email = f.readDataFromexcel("OrganizationData", 1, 2);
	op.getEmail().sendKeys(email);
	WebElement element = op.getIndustrydrop();

	s.selectOptionFromDropdownByContains(element, "Engineering");
	String Billingaddress = f.readDataFromexcel("OrganizationData", 1, 3);
	op.getBillingaddress().sendKeys(Billingaddress);
	String shippingaddress = f.readDataFromexcel("OrganizationData", 1, 7);
	op.getShippingaddress().sendKeys(shippingaddress);
	String billingstate = f.readDataFromexcel("OrganizationData", 1, 5);
	op.getBillingstate().sendKeys(billingstate);
	String shippingstate= f.readDataFromexcel("OrganizationData", 1, 9);
	op.getShippingstate().sendKeys(shippingstate);
	String billingcity = f.readDataFromexcel("OrganizationData", 1, 4);
	op.getBillingcity().sendKeys(billingcity);
	String shippingcity = f.readDataFromexcel("OrganizationData", 1, 8);
	op.getShippingcity().sendKeys(shippingcity);
	String billingcountry = f.readDataFromexcel("OrganizationData", 1,6);
	op.getBillingcountry().sendKeys(billingcountry);
	String shippingcountry = f.readDataFromexcel("OrganizationData", 1, 10);
	op.getShippingcountry().sendKeys(shippingcountry);
	
	s.softassert(Actual, Expected);
	
}
}
