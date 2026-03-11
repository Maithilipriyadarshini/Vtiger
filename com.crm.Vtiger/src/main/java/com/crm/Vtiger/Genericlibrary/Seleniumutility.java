package com.crm.Vtiger.Genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

public class Seleniumutility {
public void maximizeBrowser(WebDriver d)
{
	d.manage().window().maximize();
}
public void implicitWait(WebDriver d)
{
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
}
public void navigateToapplication(WebDriver d,String url)
{
	d.get(url);
}
public void closebrowser(WebDriver d)
{
	d.quit();
}
public void mouseHover(WebDriver d, WebElement ele)
{
	Actions a=new Actions(d);
	a.moveToElement(ele).perform();
}
public void selectOptionFromDropdownByContains(WebElement element, String text)
{
Select s= new Select(element);
s.selectByContainsVisibleText(text);
}
public void softassert(String actual, String expected)
{
	SoftAssert sa= new SoftAssert();
	sa.assertEquals(actual, expected);
	sa.assertAll();
	
}
}
