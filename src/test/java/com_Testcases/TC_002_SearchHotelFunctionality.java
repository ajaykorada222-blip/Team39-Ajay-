package com_Testcases;

import org.testng.annotations.Test;

import com_Page_Objects.SearchHotel;

public class TC_002_SearchHotelFunctionality  extends  TC_001_LoginFunctionality{
	
	public SearchHotel sHotel;
	
	@Test
	public void SearchTest() {
		sHotel=new SearchHotel(driver);
		sHotel.location();
		sHotel.rooms();
		sHotel.indate();
		sHotel.outdate();
		sHotel.adults();
		sHotel.btn();
	}
}
