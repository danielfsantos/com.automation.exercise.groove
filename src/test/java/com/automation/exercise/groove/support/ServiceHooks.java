package com.automation.exercise.groove.support;

import io.cucumber.java.After;

public class ServiceHooks {

	@After
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
