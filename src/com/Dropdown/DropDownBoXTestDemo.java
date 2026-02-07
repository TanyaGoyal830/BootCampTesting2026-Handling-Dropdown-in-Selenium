//write a selenium program using webdriver count no of items in list box and print in console.
package com.Dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Utility.Helper;

public class DropDownBoXTestDemo {
	WebDriver driver;
	@Test
	public void FBlaunch() throws Exception {
		driver = Helper.startBrowser("Edge");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		WebElement Country_Dropdown = driver.findElement(By.id("country"));
		Select countrylist = new Select(Country_Dropdown);
		countrylist.selectByIndex(9);
		Thread.sleep(5000);
		
		WebElement option = countrylist.getFirstSelectedOption();
		String countryindex = option.getText();
		System.out.println(countryindex);
		
		List<WebElement> county_list = countrylist.getOptions();
		int total_county = county_list.size();
		System.out.println("total county's in Dropdown list:" + total_county);
		
		for (WebElement ele : county_list) {
			String country_name = ele.getText();
			System.out.println("country names are:" + country_name);
		}
		driver.quit();
	
	}

}
