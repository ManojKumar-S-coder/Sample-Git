package com.omrbranch.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.omrbranch.baseclass.BaseClass;

public class SelectHotelPage extends BaseClass {

	public SelectHotelPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h5[text()='Select Hotel']")
	private WebElement textSelectHotel;

	@FindBy(xpath = "//label[text()='Price low to high']")
	private WebElement rdoPriceLowToHigh;

	@FindBy(xpath = "//label[text()='Name Descending']")
	private WebElement rdoNameDescending;

	@FindBy(xpath = "//label[text()='Suite']")
	private WebElement chkSuite;

	@FindBy(xpath = "//div[@id='hotellist']//h5")
	private List<WebElement> allHotelNames;
	
	@FindBy(xpath = "//div[@class='prize']//h2")
	private List<WebElement> allPrices;

	public String getSelectHotelMessage() {
		String elementGetText = elementGetText(textSelectHotel);
		return elementGetText;
	}

	public void clickSortOptionPriceByLowToHigh() {
		elementClickJS(rdoPriceLowToHigh);
	}
	
//	public boolean verifyHotelPriceByLowToHigh() {
//		List<String> devOrder = new ArrayList<String>();
//		List<String> qaOrder = new ArrayList<String>();
//		for(WebElement price : allPrices) {
//			String elementGetText = elementGetText(price);
//			devOrder.add(elementGetText.replaceAll("[$ ,]", ""));
//		}
//		qaOrder.addAll(devOrder);
//		Collections.sort(qaOrder);
//		boolean equals = qaOrder.equals(devOrder);
//		return equals;
//	}

	public boolean verifyHotelPriceByLowToHigh() {
	    List<Integer> devOrder = new ArrayList<>();
	    List<Integer> qaOrder = new ArrayList<>();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    List<WebElement> allPrices = wait.until(
	            ExpectedConditions.refreshed(
	                    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='prize']//h2"))
	            )
	    );

	    for (WebElement price : allPrices) {
	        String elementGetText = elementGetText(price).replaceAll("[^0-9]", "");
	        if (!elementGetText.isEmpty()) {
	            devOrder.add(Integer.parseInt(elementGetText));
	        }
	    }

	    qaOrder.addAll(devOrder);
	    Collections.sort(qaOrder);

	
	    return !qaOrder.equals(devOrder);
	}


	public void clickSortOptionHotelNameDes() {

	}

	public void verifyHotelNameDes() {

	}

	public void clickRoomType(String roomtype) {
		switch (roomtype) {
		case "Suite":

			break;
		case "Deluxe":

			break;
		case "Standard":

			break;
		case "Luxury":

			break;
		case "Studio":

			break;

		default:
			break;
		}
	}

	public void verifyHotelNameEndsWithSuiteRoomType(String roomType) {

	}

	public void getRoomTypeHeaderName(String roomType) {

	}

}