package com.automation.e2eTests.step_definition;

import com.automation.e2eTests.page_objects.logoutPage;
import com.automation.e2eTests.page_objects.LoginPage;
import com.automation.e2eTests.utils.ConfigFileReader;
import com.automation.e2eTests.utils.SeleniumUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
//import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {

	public SeleniumUtils seleniumUtils;
	public ConfigFileReader configFileReader;
	public LoginPage loginPage;
	public logoutPage homePage;

	public LoginStepDefinition() {
		seleniumUtils = new SeleniumUtils();
		configFileReader = new ConfigFileReader();
		loginPage = new LoginPage();
		homePage = new logoutPage();
	}

	/*Login*/
	
		@Given("Je suis sur la page de connexion de l'administration")
		public void jeSuisSurLaPageDeConnexionDeLAdministration() {
			
			seleniumUtils.get(configFileReader.getProperties("home.url"));
			   
		}
		   
		@When("Je saisis email")
		public void jeSaisisEmail() {
			
			seleniumUtils.writeText(LoginPage.getEmail(), configFileReader.getProperties("home.username"));
		   
		}
		@When("Je saisis le password")
		public void jeSaisisLePassword() {
			
			seleniumUtils.writeText(LoginPage.getPassword(), configFileReader.getProperties("home.password"));
		   
		}
		@When("Je clique sur le bouton {string}")
		public void jeCliqueSurLeBouton(String string) {
			
			seleniumUtils.click(LoginPage.getBtnLogin());
		  
		}
		
		/*Logout*/
		@Then("Je devrais être redirigé vers la page du tableau de bord")
		public void jeDevraisÊtreRedirigéVersLaPageDuTableauDeBord() {
		   
		}
}



