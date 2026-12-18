package com.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.cs.annotations.FrameworkAnnotations;
import com.pages.LoginPage;
import com.pages.ShoppingCartPage;

public class ShoppingCartTest extends BaseTest {

	@FrameworkAnnotations(author = "Vishwas", category = "Smoke")
	@Test(priority = 1, description = "Verify Prodcut is added to the card")
	public void verifyProductAddedToCard() {
		LoginPage login = new LoginPage();
		login.entreLoginDetails(prop.getProperty("username"), prop.getProperty("password"));
		ShoppingCartPage cart = new ShoppingCartPage();
		cart.addProductToCard();
		assertEquals(prop.getProperty("productNameToAdd"), cart.getCardProductName());
	}

	@FrameworkAnnotations(author = "Vishwas", category = "Smoke")
	@Test(priority = 2, description = "Verify Prodcut is removed from the card")
	public void verifyProductRemovedFromCard() {
		LoginPage login = new LoginPage();
		login.entreLoginDetails(prop.getProperty("username"), prop.getProperty("password"));
		ShoppingCartPage cart = new ShoppingCartPage();
		cart.removeProductFromCard();
		assertEquals("Add to cart", cart.getRemoveProductButtonText());
	}
}
