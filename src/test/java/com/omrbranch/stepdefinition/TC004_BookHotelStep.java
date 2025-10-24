package com.omrbranch.stepdefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC004_BookHotelStep {
	
	

	@When("User adds Guest Details {string},{string},{string},{string} and {string}")
	public void userAddsGuestDetailsAnd(String string, String string2, String string3, String string4, String string5) {
	}
	
	@When("User adds GST Details {string},{string} and {string}")
	public void userAddsGSTDetailsAnd(String string, String string2, String string3) {
	}
	
	@When("User adds Special Request {string}")
	public void userAddsSpecialRequest(String string) {
	}
	
	@When("User enters payment details, proceed with Card Type {string}")
	public void userEntersPaymentDetailsProceedWithCardType(String string, io.cucumber.datatable.DataTable dataTable) {
	}
	
	@Then("User should verify booking confirmation message {string} and save the order ID")
	public void userShouldVerifyBookingConfirmationMessageAndSaveTheOrderID(String string) {
	   
	}
	
	@Then("User should verify same selected hotel is booked or not")
	public void userShouldVerifySameSelectedHotelIsBookedOrNot() {
	   
	}
	
	

	@When("User clicks credit card")
	public void userClicksCreditCard() {
	   
	}
	@When("User clicks submit without entering payment details")
	public void userClicksSubmitWithoutEnteringPaymentDetails() {
	  
	}
	@Then("User should verify after payment details error message {string}, {string}, {string},{string}, {string} and {string}")
	public void userShouldVerifyAfterPaymentDetailsErrorMessageAnd(String string, String string2, String string3, String string4, String string5, String string6) {
	   
	}
	
	
	@When("User enters UPI details {string} and clicks submit")
	public void userEntersUPIDetailsAndClicksSubmit(String string) {
	    
	}
	

	@When("User clicks UPI")
	public void userClicksUPI() {
	    
	}
	@Then("User should verify after payment details error message {string}")
	public void userShouldVerifyAfterPaymentDetailsErrorMessage(String string) {
	   
	}















}
