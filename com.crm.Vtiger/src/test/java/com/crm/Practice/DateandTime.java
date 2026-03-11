package com.crm.Practice;

import com.crm.Vtiger.Genericlibrary.JavaUtility;

public class DateandTime {
public static void main(String[] args) {
	JavaUtility j=new JavaUtility();
	String date = j.getDateAndTime("dd-MM-yyyy");
	System.out.println(date);
}
}
