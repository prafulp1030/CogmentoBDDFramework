package com.orange.hrm.utils;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverFactory {
	
	
	public static void initDriver(String browserName)  {
		
		
			WebDriver driver = null;
			if(browserName.equalsIgnoreCase("CHROME"))
			{
				driver = new ChromeDriver();
			}
			else if(browserName.equalsIgnoreCase("EDGE"))
			{
				driver = new EdgeDriver();
			}
			else if(browserName.equalsIgnoreCase("FIREFOX"))
			{
				driver = new FirefoxDriver();
			}
			else if(browserName.equalsIgnoreCase("IE"))
			{
				driver = new InternetExplorerDriver();
			}
			else if(browserName.equalsIgnoreCase("INCOGNITO"))
			{
				driver = new ChromeDriver(new ChromeOptions().addArguments("--incognito"));
			}
			else if(browserName.equalsIgnoreCase("HEADLESS"))
			{
				driver = new ChromeDriver(new ChromeOptions().addArguments("--headless"));
			}
			else
			{
				System.out.println("Pls Enter valid browser name " +browserName);
			}
			
			DriverManager.setDriver(driver);
			

		}		

}
