package com_Testcases;

import org.testng.annotations.Test;

import com_Page_Objects.BookHotel;

public class TC_004_BookHotel extends TC_003_SelectHotel{
	
	public BookHotel bHotel;
	
	@Test
	public void bookTest() {
		
		bHotel= new BookHotel(driver);
		bHotel.firstname();
		bHotel.lastname();
		bHotel.address();
		bHotel.cardnumber();
		bHotel.cardType();
		bHotel.expiryMonth();
		bHotel.expiryYear();
		bHotel.cvvNum();
		bHotel.bookNow();
		bHotel.success();
	}
	

}
