package com_Page_Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotel {
	
	public static WebDriver driver;
	
	public SelectHotel(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(xpath="//input[@name='radiobutton_2']") WebElement radiobtn;
	@FindBy(xpath ="//input[@type='submit']") WebElement submit;
	
	public void radiobutton() {
		radiobtn.click();
	}
	public void continueButton() {
		submit.click();
	}

}
