package com.stepDefinitionTestNG;

import java.time.Duration;

import com.pages.ProfilePage;
import com.setup.BaseSteps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Profile {
	ProfilePage profile = new ProfilePage();
	
	@When("User navigates to the website")
	public void user_navigates_to_the_website() {
	    System.out.println("H11");
	    BaseSteps.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("enters {string} and {string}")
	public void enters_valid_username_and_password(String orangeUserNameSD, String orangePasswordSD) {
		System.out.println("H12");
		profile.enterDetails(orangeUserNameSD,orangePasswordSD);	
	}
	
	
//successful
	@Then("user is successfully logged in")
	public void user_is_successfully_logged_in() throws InterruptedException {
		System.out.println("Login is Successful");
//		BaseSteps.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Thread.sleep(5000);
		BaseSteps.quitDriver();
	}
	
	//unsuccessful
	@Then("user gets an error message")
	public void user_gets_an_error_message() throws InterruptedException {
	    System.out.println("Invalid");
	    profile.getErrorMessage();
	    
	    Thread.sleep(5000);
		BaseSteps.quitDriver();
	}
	
}
