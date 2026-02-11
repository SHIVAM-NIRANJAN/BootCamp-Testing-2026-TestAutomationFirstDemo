package com.coforge.AutomationTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestAutomation {
	
	WebDriver Driver;
	String ChromeBaseUrl1 = "https://opensource-demo.orangehrmlive.com/";
	String ChromeBaseurl2="https://demo.opencart.com/";
	String FirefoxBaseUrl = "http://www.bing.com/";
	String FirefoxBaseurl2="https://www.freecrm.com";
	String EdgeBaseurl="http://www.half.ebay.com/";
	
	@Test(priority = 1)
	public void ChromeTest() {
	       Driver = new ChromeDriver();
	       Driver.get(ChromeBaseUrl1);
	       Driver.manage().window().maximize();
	       String expectedurl1 ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	       System.out.println(Driver.getTitle());
	       String actualurl1 = Driver.getCurrentUrl();
	       System.out.println(Driver.getTitle());
	       System.out.println(Driver.getCurrentUrl());
	       int urlLength = actualurl1.length();
	       System.out.println("Current url :" +actualurl1);
	       System.out.println("URL Length :" +urlLength); 
	       
	       if(actualurl1.equals(expectedurl1)) {
	    	   System.out.println("Url matched : TestScript Passed : you are on the right page .......!");
	    	   
	       }else {
	    	   System.out.println("Url not matched : TestScript Failed  .......!");
	    	   
	       }
	       Driver.quit();
	       Driver = new ChromeDriver();
	       Driver.get(ChromeBaseurl2);
	       Driver.manage().window().maximize();
	       
	       String expectedurl2 ="https://demo.opencart.com/";
	       System.out.println(Driver.getTitle());
	       String actualurl2 = Driver.getCurrentUrl();
	       System.out.println(Driver.getCurrentUrl());
	       int urlLength2 = actualurl2.length();
	       System.out.println("Current url :" +actualurl2);
	       System.out.println("URL Length :" +urlLength2);
	       
	       if(actualurl2.equals(expectedurl2)) {
	    	   System.out.println("Url matched : TestScript Passed : you are on the right page .......!");
	    	   
	       }else {
	    	   System.out.println("Url not matched : TestScript Failed  .......!");
	    	   
	       }
	       Driver.quit();
	       
		
		

	}
	@Test(priority = 2)
	
   public void EdgeTest() {
	   Driver = new EdgeDriver();
       Driver.get(EdgeBaseurl);
       Driver.manage().window().maximize();
       
       String expectedurl3 ="https://www.half.ebay.com/";
       System.out.println(Driver.getTitle());
       String actualurl3 = Driver.getCurrentUrl();
       System.out.println(Driver.getCurrentUrl());
       int urlLength3 = actualurl3.length();
       System.out.println("Current url :" +actualurl3);
       System.out.println("URL Length :" +urlLength3);
       
       if(actualurl3.equals(expectedurl3)) {
    	   System.out.println("Url matched : TestScript Passed : you are on the right page .......!");
    	   
       }else {
    	   System.out.println("Url not matched : TestScript Failed  .......!");
    	   
       }
       Driver.quit();
       
       
		
		
	}
	@Test(priority = 3)

    public void Firefox() {
    	Driver = new FirefoxDriver();
	       Driver.get(FirefoxBaseUrl);
	       Driver.manage().window().maximize();
	       String expectedurl4 ="http://www.bing.com/";
	       System.out.println(Driver.getTitle());
	       String actualurl4 = Driver.getCurrentUrl();
	       System.out.println(Driver.getCurrentUrl());
	       int urlLength4 = actualurl4.length();
	       System.out.println("Current url :" +actualurl4);
	       System.out.println("URL Length :" +urlLength4);
	       
	       if(actualurl4.equals(expectedurl4)) {
	    	   System.out.println("Url matched : TestScript Passed : you are on the right page .......!");
	    	   
	       }else {
	    	   System.out.println("Url not matched : TestScript Failed  .......!");
	    	   
	    	   
	       }
	       Driver.quit();
	       Driver = new FirefoxDriver();
	       Driver.get(FirefoxBaseurl2);
	       Driver.manage().window().maximize();
	       String expectedurl5 ="https://www.freecrm.com/";
	       System.out.println(Driver.getTitle());
	       String actualurl5 = Driver.getCurrentUrl();
	       System.out.println(Driver.getCurrentUrl());
	       int urlLength5 = actualurl5.length();
	       System.out.println("Current url :" +actualurl5);
	       System.out.println("URL Length :" +urlLength5);
	       
	       if(actualurl5.equals(expectedurl5)) {
	    	   System.out.println("Url matched : TestScript Passed : you are on the right page .......!");
	    	   
	       }else {
	    	   System.out.println("Url not matched : TestScript Failed  .......!");
	    	   
	       }
	       Driver.quit();

   }
 

}
