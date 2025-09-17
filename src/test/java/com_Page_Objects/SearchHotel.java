package com_Page_Objects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SearchHotel {
	
	public static WebDriver driver;
	public Select sc;
	public SearchHotel(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
		}
	
	@FindBy(id="location") WebElement drplocation;
	
	@FindBy(id="room_nos") WebElement numOfRooms;
	
	@FindBy(xpath="//input[@id ='datepick_in']") WebElement checkindate;
	
	@FindBy(xpath="//input[@id ='datepick_out']") WebElement checkoutdate;
	
	@FindBy(xpath="//select[@name='adult_room']") WebElement adult;
	
	@FindBy(xpath = "//input[@name='Submit']") WebElement searchbtn;
	
	public void location() {
		sc= new Select(drplocation);
		sc.selectByIndex(1);
	}
	
	public void rooms() {
		sc= new Select(numOfRooms);
		sc.selectByIndex(1);
	}
	
	public void indate() {
		checkindate.sendKeys("25/08/2025");
	}
	public void outdate() {
		checkoutdate.sendKeys("27/08/2025");
	}
	
	public void adults() {
		sc=new Select(adult);
		sc.selectByIndex(1);
	}
	public void btn() {
		searchbtn.click();
	}

}
