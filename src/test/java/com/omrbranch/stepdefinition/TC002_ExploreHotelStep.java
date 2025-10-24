package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.objectmanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC002_ExploreHotelStep {

	PageObjectManager pom= new PageObjectManager();
	@When("User searches hotel {string}, {string}, {string}, {string}, {string}, {string}, {string} and {string}")
	public void userSearchesHotelAnd(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
	    pom.getExploreHotelPage().searchHotels(string, string2, string3,string4,string5,string6, string7, string8);
	    }
	@Then("User should verify after search hotel success message {string}")
	public void userShouldVerifyAfterSearchHotelSuccessMessage(String actualHotelText) {
	    String selectHotelMessage = pom.getSelectHotelPage().getSelectHotelMessage();
	    Assert.assertEquals("Verify success Message after login", actualHotelText , selectHotelMessage);
	}
	
	@When("User searches hotel {string}, {string}, {string}, {string}, {string} and {string}")
	public void userSearchesHotelAnd(String string, String string2, String string3, String string4, String string5, String string6) {
	  pom.getExploreHotelPage().searchMandatoryHotels(string, string2, string3, string4, string5, string6);
	}

	@Then("User clicks Search button")
	public void userClicksSearchButton() {
		 pom.getExploreHotelPage().clickSearchButton();
	}
	@Then("User should verify after search hotel error message {string}, {string}, {string}, {string}, {string} and {string}")
	public void userShouldVerifyAfterSearchHotelErrorMessageAnd(String string, String string2, String string3, String string4, String string5, String string6) {
	    String stateNameErrorMessage = pom.getExploreHotelPage().getStateNameErrorMessage();
	    Assert.assertEquals("Verify success Message after login", string , stateNameErrorMessage);
	    String cityNameErrorMessage = pom.getExploreHotelPage().getCityNameErrorMessage();
	    Assert.assertEquals("Verify success Message after login", string2 , cityNameErrorMessage);
	    String checkInDateErrorMessage = pom.getExploreHotelPage().getCheckInDateErrorMessage();
	    Assert.assertEquals("Verify success Message after login", string3 , checkInDateErrorMessage);
	    String checkOutDateErrorMessage = pom.getExploreHotelPage().getCheckOutDateErrorMessage();
	    Assert.assertEquals("Verify success Message after login", string4 , checkOutDateErrorMessage);
	    String noOfRoomsErrorMessage = pom.getExploreHotelPage().getNoOfRoomsErrorMessage();
	    Assert.assertEquals("Verify success Message after login", string5 , noOfRoomsErrorMessage);
	    String noOfAdultsErrorMessage = pom.getExploreHotelPage().getNoOfAdultsErrorMessage();
	    Assert.assertEquals("Verify success Message after login", string6 , noOfAdultsErrorMessage);
	}

	@When("User clicks sort from low to high")
	public void userClicksSortFromLowToHigh() {
		pom.getSelectHotelPage().clickSortOptionPriceByLowToHigh();
		
	}
	@Then("User should verify after sorting that prices are listed from low to high")
	public void userShouldVerifyAfterSortingThatPricesAreListedFromLowToHigh() {
		boolean verifyHotelPriceByLowToHigh = pom.getSelectHotelPage().verifyHotelPriceByLowToHigh();
		Assert.assertFalse("Order is not listed from low to high", verifyHotelPriceByLowToHigh);
	   
	}
	
	@When("User clicks sort from descending order")
	public void userClicksSortFromDescendingOrder() {
	   
	}
	@Then("User should verify after sorting that names are in descending order")
	public void userShouldVerifyAfterSortingThatNamesAreInDescendingOrder() {
	    
	}

	@When("User applies filter for room types ending with {string}")
	public void userAppliesFilterForRoomTypesEndingWith(String string) {
	   
	}
	@Then("User should verify that all listed room types end with {string}")
	public void userShouldVerifyThatAllListedRoomTypesEndWith(String string) {
	    
	}
	@Then("User should verify the header contains {string}")
	public void userShouldVerifyTheHeaderContains(String string) {
	  
	}

}