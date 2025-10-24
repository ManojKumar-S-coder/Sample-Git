package com.omrbranch.pages;

import java.awt.AWTException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;

public class LoginPage extends BaseClass{
	
	public 	LoginPage() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="email")
	private WebElement txtEmailId;
	
	@FindBy(id="pass")
	private WebElement txtPassword;
	
	@FindBy(xpath="//button[text()='Login']")
	private WebElement btnLogin;
	
	@FindBy(xpath="//b[contains(text(),'Invalid Login details')]")
	private WebElement textLoginErrorMessage;
	
	public void login(String userName, String password) {
		elementSendKeysEnter(txtEmailId, userName);
		elementSendKeysEnter(txtPassword, password);
		elementClick(btnLogin);
		
	}
	
	public void loginWithEnterKey(String userName, String password) throws AWTException {
		elementSendKeysEnter(txtEmailId, userName);
		elementSendKeysEnter(txtPassword, password);
		enterKey();
	}
	
	public String getLoginErrorMessageText() {
		String elementGetText = elementGetText(textLoginErrorMessage);
		return elementGetText;	
	}

}
