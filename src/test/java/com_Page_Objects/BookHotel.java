package com_Page_Objects;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class BookHotel {
	
	public static WebDriver driver;
	public  Select sc;
	public BookHotel(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
	}

	@FindBy (xpath = "//input[@name='first_name']") WebElement first;
	@FindBy (xpath = "//input[@name='last_name']") WebElement last;
	@FindBy (xpath = "//textarea[@name='address']") WebElement add;
	@FindBy (xpath = "//input[@name='cc_num']") WebElement cardno;
	@FindBy (xpath = "//select[@name='cc_type']") WebElement ctype;
	@FindBy (xpath = "//select[@name='cc_exp_month']") WebElement month;
	@FindBy (xpath = "//select[@name='cc_exp_year']") WebElement year;
	@FindBy (xpath = "//input[@name='cc_cvv']") WebElement cvv;
	@FindBy (xpath = "//input[@name='book_now']") WebElement submit;
	
   public void firstname() {
		first.sendKeys("Ajay");
	}
	
	public void lastname() {
		last.sendKeys("korada");
	}
	
	public void address() {
		add.sendKeys("vizag");
	}
	
	public void cardnumber() {
		cardno.sendKeys("9121732208912173");
	}
	
	public void cardType() {
		sc=new Select(ctype);
		sc.selectByContainsVisibleText("VISA");
	}
	
	public void expiryMonth() {
		sc=new Select(month);
		sc.selectByContainsVisibleText("March");
	}
	
	public void expiryYear() {
		sc=new Select(year);
		sc.selectByContainsVisibleText("2029");
	}
	
	public void cvvNum() {
		cvv.sendKeys("366");
	}
	
	public void bookNow() {
		submit.click();
		
	}
	
	
	
	public void success() {
		
		String expectedText="Adactin.com - Book A Hotel";
		String actualtext=driver.getTitle();
		System.out.println(actualtext);
		
		
		SoftAssert soft = new SoftAssert();
		if(expectedText.equals(actualtext)) {
			soft.assertTrue(true);
			System.out.println("page loaded successfully");
		}
		else{
			soft.assertTrue(false);
			System.out.println("page not loaded successfully");
		}
	
/*	@Test(dataProvider = "booking")
	public void booking(String firstN , String lastN, String addN, String cardnoN) {
		
		first.sendKeys(firstN);
		last.sendKeys(lastN);
		add.sendKeys(addN);
		cardno.sendKeys(cardnoN);
		
	}
	@DataProvider(name="booking")
	public String[][] bookkinghotel() {
		String data[][]= {
				{"Admin","Adiminuuuu","ksv","1234567890123456"},
				
		};
		return data;

	}*/
	}
}

