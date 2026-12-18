package com.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.cs.annotations.FrameworkAnnotations;
import com.pages.CheckoutPage;
import com.pages.LoginPage;

public class CheckoutTest extends BaseTest {
	@FrameworkAnnotations(author = "Vishwas", category = "Smoke")
	@Test(priority = 1, description = "Verify Checkout process")
	public void verifyProductAddedToCard() {
		LoginPage login = new LoginPage();
		login.entreLoginDetails(prop.getProperty("username"), prop.getProperty("password"));
		CheckoutPage checkout = new CheckoutPage();
		checkout.completeCheckOut(prop.getProperty("firstName"), prop.getProperty("lastName"),
				prop.getProperty("zipCode"));
		assertEquals("Thank you for your order!", checkout.getOrderCompleteSuccessText());

	}
}
