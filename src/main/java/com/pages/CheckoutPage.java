package com.pages;

import org.openqa.selenium.By;

import com.cs.enums.WaitType;

import SeleniumUtils.Utils;

public class CheckoutPage {
	private static final By BTN_SHOPPINGCART = By.xpath("//div[@id='shopping_cart_container']/a");
	private static final By BTN_CHECKOUT = By.id("checkout");
	private static final By TXT_FIRSTNAME = By.id("first-name");
	private static final By TXT_LASTNAME = By.id("last-name");
	private static final By TXT_ZIPCODE = By.id("postal-code");
	private static final By BTN_CONTINUE = By.id("continue");
	private static final By BTN_FINISH = By.id("finish");
	private static final By TXT_COMPLETETEXT = By.xpath("//div/h2");

	public void completeCheckOut(String firstName, String lastName, String zipCode) {
		for (int i = 1; i <= 3; i++) {
			Utils.clickElement(By.xpath("(//div[@class='pricebar']//button)[" + i + "]"), WaitType.CLICKABLE,
					"Add to cart");
		}
		Utils.clickElement(BTN_SHOPPINGCART, WaitType.CLICKABLE, "Shopping Cart");
		Utils.clickElement(BTN_CHECKOUT, WaitType.CLICKABLE, "Checkout");
		Utils.type(TXT_FIRSTNAME, firstName, WaitType.PRESENCE, "First Name");
		Utils.type(TXT_LASTNAME, lastName, WaitType.PRESENCE, "Last Name");
		Utils.type(TXT_ZIPCODE, zipCode, WaitType.PRESENCE, "Zip Code");
		Utils.clickElement(BTN_CONTINUE, WaitType.CLICKABLE, "Continue");
		Utils.clickElement(BTN_FINISH, WaitType.CLICKABLE, "Finish");
	}

	public String getOrderCompleteSuccessText() {
		return Utils.getText(TXT_COMPLETETEXT, WaitType.PRESENCE, "Order Completion Success Message");
	}
}