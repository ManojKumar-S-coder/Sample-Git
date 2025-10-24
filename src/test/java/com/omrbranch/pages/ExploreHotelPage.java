package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;

public class ExploreHotelPage extends BaseClass {
	
	public ExploreHotelPage() {
		PageFactory.initElements(driver, this ); 
	}
	
	@FindBy(xpath = "//a[@data-testid='username']")
	private WebElement textLoginMessage;

	@FindBy(id = "state")
	private WebElement ddnState;

	@FindBy(id = "city")
	private WebElement ddnCity;

	@FindBy(id = "room_type")
	private WebElement ddnRoomType;

	@FindBy(name = "check_in")
	private WebElement btnCheckIn;

	@FindBy(name = "check_out")
	private WebElement btnCheckOut;

	@FindBy(id = "no_rooms")
	private WebElement ddnRooms;

	@FindBy(id = "no_adults")
	private WebElement ddnNoOfAdults;

	@FindBy(id = "no_child")
	private WebElement txtChild;

	@FindBy(id = "hotelsearch_iframe")
	private WebElement frameHotelSearch;

	@FindBy(id = "searchBtn")
	private WebElement btnSearch;

	@FindBy(xpath = "//div[@id='invalid-state']")
	private WebElement stateErrorMessage;
	
	@FindBy(xpath = "//div[@id='invalid-city']")
	private WebElement cityErrorMessage;
	
	@FindBy(xpath = "//div[@id='invalid-check_in']")
	private WebElement checkInErrorMessage;
	
	@FindBy(xpath = "//div[@id='invalid-check_out']")
	private WebElement checkOutErrorMessage;
	
	@FindBy(id = "invalid-no_rooms")
	private WebElement noOfRoomsErrorMessage;
	
	@FindBy(id = "invalid-no_adults")
	private WebElement noOfAdultErrorMessage;
	
	public String getLoginMessageText() {
		String elementGetText = elementGetText(textLoginMessage);
		return elementGetText;
}
	public void searchMandatoryHotels(String state, String city, String checkInDate, String checkOutDate,
			String noOfRooms, String noOfAdults) {
		dropDownByContainsVisibleText(ddnState, state);
		dropDownByContainsVisibleText(ddnCity, city);
		selectDate(btnCheckIn, checkInDate);
		selectDate(btnCheckOut, checkOutDate);
		dropDownByContainsVisibleText(ddnRooms, noOfRooms);
		dropDownByContainsVisibleText(ddnNoOfAdults, noOfAdults);
		frameByWebElement(frameHotelSearch);
		elementClick(btnSearch);
		defaultContent();

	}

	public void searchHotels(String state, String city, String roomType, String checkInDate, String checkOutDate, String noOfRooms,
			String noOfAdults, String noOfChildren) {
		dropDownByContainsVisibleText(ddnState, state);
		dropDownByContainsVisibleText(ddnCity, city);
		selectDate(btnCheckIn, checkInDate);
		selectDate(btnCheckOut, checkOutDate);
		dropDownByContainsVisibleText(ddnRooms, noOfRooms);
		dropDownByContainsVisibleText(ddnNoOfAdults, noOfAdults);
		elementsendKeys(txtChild, noOfChildren);
		frameByWebElement(frameHotelSearch);
		elementClick(btnSearch);
		defaultContent();
	}

	public void clickSearchButton() {
		frameByWebElement(frameHotelSearch);
		elementClick(btnSearch);
		defaultContent();
	}

	public String getStateNameErrorMessage() {
		String elementGetText = elementGetText(stateErrorMessage);
		return elementGetText;
	}

	public String getCityNameErrorMessage() {
		String elementGetText = elementGetText(cityErrorMessage);
		return elementGetText;
	}

	public String getCheckInDateErrorMessage() {
		String elementGetText = elementGetText(checkInErrorMessage);
		return elementGetText;
	}

	public String getCheckOutDateErrorMessage() {
		String elementGetText = elementGetText(checkOutErrorMessage);
		return elementGetText;
	}

	public String getNoOfRoomsErrorMessage() {
		String elementGetText = elementGetText(noOfRoomsErrorMessage);
		return elementGetText;
	}

	public String getNoOfAdultsErrorMessage() {
		String elementGetText = elementGetText(noOfAdultErrorMessage);
		return elementGetText;
	}


}

	

