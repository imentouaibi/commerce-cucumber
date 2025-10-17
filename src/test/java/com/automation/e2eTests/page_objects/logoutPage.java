package com.automation.e2eTests.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.automation.e2eTests.utils.BasePage;
import com.automation.e2eTests.utils.Setup;

public class logoutPage extends BasePage{

	@FindBy(how = How.XPATH, using = "(//div[@id='sidebar-overlay'])[1]")
	private static WebElement Menu;
	
	@FindBy(how = How.XPATH, using = "(//a[@class='nav-link active'])[1]")
	private static WebElement Dashboard;
	
	@FindBy(how = How.XPATH, using = "(//a[normalize-space()='Logout'])[1]")
	private static WebElement BtnDeconnecter;
	
	public logoutPage() {
		super(Setup.getDriver());
	}
	
	public static WebElement getMenu() {
		return Menu;
	}
	
	public static WebElement getDashboard() {
		return Dashboard;
	}
	
	public static WebElement getBtnDeconnecter() {
		return BtnDeconnecter;
	}
		

}
