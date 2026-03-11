package com.crm.Vtiger.Genericlibrary;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.Homepage;
import objectRepository.Loginpage;

public class Baseclass {
	public static WebDriver d;
	Fileutility f= new Fileutility();
	Seleniumutility s= new Seleniumutility();
//preconditions
@BeforeSuite
public void connectToDatabase()
{
	Reporter.log("Database Connected Sucessfully",true);
}
@BeforeTest
public void launchingBrowser() throws IOException
{
	d= new ChromeDriver();
	
	s.maximizeBrowser(d);
	s.implicitWait(d);
	
	String url = f.readDataFromProperty("url");
	s.navigateToapplication(d,url);
	Reporter.log("Browser launched sucessfully",true);
}
@BeforeMethod
public void loginToVtiger() throws IOException
{
	String un = f.readDataFromProperty("username");
	Loginpage lp= new Loginpage(d);
	lp.getUntbx().sendKeys(un);
	String pw = f.readDataFromProperty("password");
	lp.getPwtbx().sendKeys(pw);
	lp.getLgbtn().click();
	Reporter.log("logged in sucessfully",true);
}
//postconditions
@AfterMethod
public void logoutFromVtiger()
{
Homepage hp= new Homepage(d);
WebElement ele = hp.getProfileelement();
s.mouseHover(d, ele);
hp.getSignout().click();
Reporter.log("logged out sucessfully",true);

}
@AfterTest
public void closingBrowser() 
{
s.closebrowser(d); 
Reporter.log("Browser closed sucessfully",true);
}
@AfterSuite
public void disconnectToDatabase()
{
	Reporter.log("Database disconnected sucessfully",true);	
}

}
