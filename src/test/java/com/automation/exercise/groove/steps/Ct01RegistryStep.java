package com.automation.exercise.groove.steps;

import com.automation.exercise.groove.pages.Ct01RegistryPage;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;

public class Ct01RegistryStep {

	private final Ct01RegistryPage page = new Ct01RegistryPage();

	@Dado("^que eu esteja na home$")
	public void homePage() {
		page.getPage();
	}

	@Quando("^clicar em se Sign in$")
	public void openSignIn() {
		page.clickBtnSignIn();
	}

	@Quando("^inserir um email Valido$")
	public void insertValidEmail() {
		page.insertEmail();
	}

	@Então("^clicar no botão create an account$")
	public void openCreateAnAccountPage() {
		page.clickBtnCreateAccount();
	}

	@Então("^preencher os campos de cadastro$")
	public void fillRegistrationFields() {
		page.checkRadioMr();
		page.insertInputFirstName();
		page.insertInputLastName();
		page.insertPassword();
		page.selectDaysValue();
		page.selectMonthValue();
		page.selectYearValue();
		page.insertAdress();
		page.insertCity();
		page.selectState();
		page.insertZipCode();
		page.selectCountry();
		page.insertMobilePhone();
	}

	@Quando("^clicar no botão Register$")
	public void clickRegister() {
		page.clickBtnRegister();
	}

	@Então("^a tela My Account sera apresentada$")
	public void verifyWelcomeMyccount() {
		page.welcomeTextHasVisible();
	}
}
