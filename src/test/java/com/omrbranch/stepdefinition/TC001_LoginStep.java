package com.omrbranch.stepdefinition;

import java.awt.AWTException;

import org.junit.Assert;

import com.omrbranch.objectmanager.PageObjectManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC001_LoginStep {
	 PageObjectManager pom=new PageObjectManager();

	@Given("User is on the OMR Branch hotel page")
	public void userIsOnTheOMRBranchHotelPage() {
		//Empty
	    
	}
	@When("User enters {string} and {string}")
	public void userEntersAnd(String username, String password) {
		pom.getLoginPage().login(username, password);
	    
	}
	@Then("User should verify success message after login {string}")
	public void userShouldVerifySuccessMessageAfterLogin(String expSuccessMessage) {
		String actLoginMessageText = pom.getExploreHotelPage().getLoginMessageText();
		Assert.assertEquals("Verify after login success message text", expSuccessMessage, actLoginMessageText);
		
	   
	}
	@When("User enters {string} and {string} with enter key")
	public void userEntersAndWithEnterKey(String username, String password) throws AWTException {
		pom.getLoginPage().loginWithEnterKey(username, password);
	}
	@Then("User should verify error message after login {string}")
	public void userShouldVerifyErrorMessageAfterLogin(String experrormessage) {
		String actLoginErrorMessageText = pom.getLoginPage().getLoginErrorMessageText();
		boolean contains = actLoginErrorMessageText.contains(experrormessage);
		Assert.assertTrue("Verify after login error message", contains);
	}








}
