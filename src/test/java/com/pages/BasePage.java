package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.setup.BaseSteps;

import utils.WaitUtils;

public class BasePage {
	protected WebDriver driver;
	protected WaitUtils wait;
	
	//Constructor
	public BasePage() {
		this.driver = BaseSteps.getDriver();
		this.wait = new WaitUtils(driver);
		PageFactory.initElements(driver, this);
	}
	
	protected void click(WebElement element) {
		wait.waitForClickable(element);
		element.click();
	}


	protected void type(WebElement element, String text) {
		wait.waitForVisible(element);
		element.clear();
		element.sendKeys(text);
	}


	protected String getText(WebElement element) {
		wait.waitForVisible(element);
		return element.getText();
	}
}
