package com.Edge_SeleniumWebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class NavigateGetCommand_Orangehrmlive {
	public static void main(String[] args)
	{
		System.setProperty("webdriver.Edge.driver", "C:\\SeleniumJars\\Case_Study2_SeleniumWebDriver_Navigation_Commands\\EdgeBrowserJars\\msedgedriver.exe");
		EdgeDriver driver=new EdgeDriver();
		
		//navigate.to()
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String URL=driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		URL=driver.getCurrentUrl();
		System.out.println(URL);
		
		//navigate().back()
        driver.navigate().back();
		URL=driver.getCurrentUrl();
		System.out.println(URL);
		//navigate.().forward()
		 driver.navigate().forward();
		 URL=driver.getCurrentUrl();
		 System.out.println(URL);
		
		 //navigate().refresh()
		 driver.navigate().refresh();
		
		 //getTitle()
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String ActualTitle=driver.getTitle();
		System.out.println(ActualTitle);
		String expectedTitle="OrangeHRM";
		if(ActualTitle.equals(expectedTitle)){
			System.out.println("TestCase : Pass");
		}
		else {
			System.out.println("TestCase : Fail");
		}
		System.out.println();
		System.out.println();
		
		String pageSource=driver.getPageSource();
		System.out.println(pageSource);
		
		String ActualURL= driver.getCurrentUrl();
		String ExpectedURL="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		if(ActualURL.equals(ExpectedURL)) {
			System.out.println("Status: Passed");
		}
		else {
			System.out.println("Status: Failed");
		}
		System.out.println(ActualURL);
		//Quit command
		driver.quit();
	}

}
