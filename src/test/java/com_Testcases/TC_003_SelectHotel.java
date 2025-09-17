package com_Testcases;

import org.testng.annotations.Test;

import com_Page_Objects.SelectHotel;

public class TC_003_SelectHotel extends TC_002_SearchHotelFunctionality{
	
	public SelectHotel sHotel;
	
	@Test
	public void selectTest() {
		sHotel= new SelectHotel(driver);
		sHotel.radiobutton();
		sHotel.continueButton();
		
	}

}
