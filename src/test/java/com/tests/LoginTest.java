package com.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.cs.annotations.FrameworkAnnotations;
import com.pages.LoginPage;

public class LoginTest extends BaseTest {
	@FrameworkAnnotations(author = "Vishwas", category = "Smoke")
	@Test(priority = 1, description = "Verify login process with valid credentials")
	public void verifyLoginWithValidCredentials() {
		LoginPage login = new LoginPage();
		login.entreLoginDetails(prop.getProperty("username"), prop.getProperty("password"));
		assertEquals("Swag Labs", login.getMainPageText());
	}

	@FrameworkAnnotations(author = "Vishwas", category = "Smoke")
	@Test(priority = 2, description = "Verify login process with invalid credentials")
	public void verifyLoginWithInvalidCredentials() {
		LoginPage login = new LoginPage();
		login.entreLoginDetails(prop.getProperty("invalidUsername"), prop.getProperty("invalidPassword"));
		assertEquals("Epic sadface: Username and password do not match any user in this service",
				login.getInvalidLoginErrorMsg());
	}

	@FrameworkAnnotations(author = "Vishwas", category = "Smoke")
	@Test(priority = 3, description = "Verify login process with locked user credentials")
	public void verifyLoginWithLockedCredentials() {
		LoginPage login = new LoginPage();
		login.entreLoginDetails(prop.getProperty("lockedUsername"), prop.getProperty("password"));
		assertEquals("Epic sadface: Sorry, this user has been locked out.", login.getInvalidLoginErrorMsg());
	}
}
