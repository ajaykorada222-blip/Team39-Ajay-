package com_Page_Objects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver driver;
	
	public LoginPage(WebDriver dr) {
		this.driver= dr;
		PageFactory.initElements(dr,this);
	}
	

	@FindBy(id="username") WebElement textusername;
	@FindBy(id="password") WebElement textpassword;
	@FindBy(id="login") WebElement btnlogin;
	
	public void invalid() {
		textusername.sendKeys("ajay");
		textpassword.sendKeys("Ajay123");
		btnlogin.click();
	}

	public void valid() {
		textusername.sendKeys("shahajad");
		textpassword.sendKeys("CD4455");
		btnlogin.click();
	}
	

}
