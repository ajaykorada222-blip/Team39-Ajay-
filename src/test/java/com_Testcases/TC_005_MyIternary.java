package com_Testcases;

import org.testng.annotations.Test;

import com_Page_Objects.MyIternary;

public class TC_005_MyIternary extends TC_004_BookHotel {
	
	public MyIternary my;
	@Test
	public void IternaryTest() {
		my =new MyIternary(driver);
		my.bookedIternary();
		
	}

}
