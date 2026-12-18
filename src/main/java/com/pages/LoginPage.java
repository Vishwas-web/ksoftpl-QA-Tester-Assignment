package com.pages;

import org.openqa.selenium.By;

import com.cs.enums.WaitType;

import SeleniumUtils.Utils;

public class LoginPage {
	private static final By TXT_USERNAME = By.id("user-name");
	private static final By TXT_PWD = By.id("password");
	private static final By BTN_LOGIN = By.id("login-button");

	public void entreLoginDetails(String username, String pwd) {
		Utils.type(TXT_USERNAME, username, WaitType.PRESENCE, "Username");
		Utils.type(TXT_PWD, pwd, WaitType.PRESENCE, "Password");
		Utils.clickElement(BTN_LOGIN, WaitType.CLICKABLE, "Login Button");
	}

	public String getMainPageText() {
		return Utils.getText(By.xpath("//div/div[@class='app_logo']"), WaitType.PRESENCE, "main page");
	}

	public String getInvalidLoginErrorMsg() {
		return Utils.getText(By.xpath("//h3[@role='alert']"), WaitType.PRESENCE, "Invalid login error message");
	}
}
