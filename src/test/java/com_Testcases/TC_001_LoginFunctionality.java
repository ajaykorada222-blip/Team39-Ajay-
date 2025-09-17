package com_Testcases;

import org.testng.annotations.Test;

import com_Class_Reusable.BaseClass;
import com_Page_Objects.LoginPage;

public class TC_001_LoginFunctionality extends BaseClass {
	
	public LoginPage lPage;
	
	@Test
	public void loginTest() {
		
		lPage= new LoginPage(driver);
		lPage.invalid();
		lPage.valid();
	}

}
