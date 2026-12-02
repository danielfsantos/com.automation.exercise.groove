package com.automation.exercise.groove.pages;

import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Ct02ApiFilmsPage {

	public static final String BASE_URL = "https://swapi.dev/api/films/";

	public void getUrlApiresults() {
		RestAssured.given()
				.accept(ContentType.JSON)
				.get(BASE_URL)
				.then()
				.assertThat()
				.statusCode(200);
	}

	public void resultFilmTitles() {
		List<String> titles = RestAssured.given()
				.accept(ContentType.JSON)
				.get(BASE_URL)
				.then()
				.statusCode(200)
				.body("results.title", not(empty()))
				.extract()
				.jsonPath()
				.getList("results.title", String.class);
		System.out.println(titles);
	}
}
