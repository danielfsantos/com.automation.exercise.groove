package com.automation.exercise.groove.steps;

import com.automation.exercise.groove.pages.Ct02ApiFilmsPage;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;

public class Ct02ApiFilmsStep {

	private final Ct02ApiFilmsPage page = new Ct02ApiFilmsPage();

	@Dado("^o endereço da api$")
	public void getUrlApi() {
		page.getUrlApiresults();
	}

	@Então("^a api retornara o resultado dos filmes$")
	public void returnNames() {
		page.resultFilmTitles();
	}
}
