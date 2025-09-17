package com_Page_Objects;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyIternary {
	
	public WebDriver driver;
	
	public MyIternary(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy (xpath = "//input[@name='my_itinerary']") WebElement itenarybtn;
	
	public void bookedIternary() {
		itenarybtn.click();
	}

}
