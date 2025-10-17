package com.automation.e2eTests.step_definition;
import com.automation.e2eTests.page_objects.logoutPage;
import com.automation.e2eTests.utils.SeleniumUtils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LogoutStepDefinition {

	public logoutPage LogoutPage;
	public SeleniumUtils seleniumUtils;

	public LogoutStepDefinition() {
		LogoutPage = new logoutPage();
		seleniumUtils = new SeleniumUtils();
	}

	@When("je clique sur le menu en haut à gauche")
	public void jeCliqueSurLeMenuEnHautÀGauche() {
		seleniumUtils.clickOnElementUsingJs(logoutPage.getMenu());
	}
	@When("je clique sur logout")
	public void jeCliqueSurLogout() {
		
		seleniumUtils.click(logoutPage.getBtnDeconnecter());
	}
	@Then("Je me redirige vers la page de connexion {string}")
	public void jeMeRedirigeVersLaPageDeConnexion(String string) {
	    
	}




}