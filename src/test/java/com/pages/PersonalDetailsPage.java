package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PersonalDetailsPage {
	@FindBy(xpath="//ul/li[6]/a/span") WebElement myInfoButton;
}
