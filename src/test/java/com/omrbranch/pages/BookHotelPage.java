package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;

public class BookHotelPage extends BaseClass {
	public BookHotelPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath= "//h2[contains(text(),'Book Hotel -')]")
	private WebElement textBookedHotel;
	
	@FindBy(id="own")
	private WebElement chkMyself;
	
	@FindBy(id = "user_title")
	private WebElement ddnSalution;
	
	@FindBy(id = "first_name")
	private WebElement txtFirstName;
	
	@FindBy(id = "last_name")
	private WebElement txtLastName;
	
	@FindBy(id = "user_phone")
	private WebElement txtPhone;
	
	@FindBy(id = "user_email")
	private WebElement txtUserMail;
	
	@FindBy(id = "gst")
	private WebElement chkGST;
	
	@FindBy(id = "gst_registration")
	private WebElement txtRegNo;
	
	@FindBy(id = "company_name")
	private WebElement txtCompany;
	
	@FindBy(id = "company_address")
	private WebElement txtCompanyAddress;
	
	@FindBy(id = "step1next")
	private WebElement btnNext;
	
	@FindBy(id = "other_request")
	private WebElement txtRequest;
	
	@FindBy(id = "step2next")
	private WebElement btnRequestNext;
	
	@FindBy(xpath = "//label[text()='Suite']")
	private WebElement chkSuite;
	
	@FindBy(xpath = "//h5[text()='Credit/Debit/ATM Card']")
	private WebElement btnDebitCard;
	
	@FindBy(id = "payment_type")
	private WebElement ddnPaymentType;
	
	@FindBy(id = "card_type")
	private WebElement ddnCardType;
	
	@FindBy(id = "card_no")
	private WebElement txtCardNo;
	
	
	@FindBy(id = "card_name")
	private WebElement txtCardName;
	
	@FindBy(id = "card_month")
	private WebElement ddnCardMonth;
	
	@FindBy(id = "card_year")
	private WebElement ddnCardYear;
	
	@FindBy(id = "cvv")
	private WebElement txtCVV;
	
	@FindBy(xpath = "//h5[text()='UPI']")
	private WebElement btnUPI;
	
	@FindBy(id = "upi_id")
	private WebElement txtUPIID;
	
	@FindBy(id="submitBtn")
	private WebElement btnSubmit;
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
