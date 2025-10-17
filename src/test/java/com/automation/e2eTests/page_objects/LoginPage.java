package com.automation.e2eTests.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.automation.e2eTests.utils.BasePage;
import com.automation.e2eTests.utils.Setup;

public class LoginPage extends BasePage{

	/*Retrieve element*/
	@FindBy(how = How.ID, using= "Email")
	private static WebElement Email;

	@FindBy(how = How.ID, using= "Password")
	private static WebElement Password;

	@FindBy(how = How.XPATH, using= "//button[normalize-space()='Log in']")
	private static WebElement btnLogin;
	
	@FindBy(how = How.XPATH, using= "//p[normalize-space()='Catalog']")
	private static WebElement Catalog;

	public LoginPage() {
		super(Setup.getDriver());

	}
    
	public static WebElement getEmail() {
		return Email;
	}
	
	public static WebElement getPassword() {
		return Password;
	}
	
	public static WebElement getBtnLogin() {
		return btnLogin;
	}

	public static WebElement getCatalog() {
		return Catalog;
	}


}
