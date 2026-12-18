package com.pages;

import static com.cs.ReadPropertyFile.ReadPropertyFile.prop;

import org.openqa.selenium.By;

import com.cs.enums.WaitType;

import SeleniumUtils.Utils;

public class ShoppingCartPage {
	private static final By BTN_SHOPPINGCART = By.xpath("//div[@id='shopping_cart_container']/a");
	private static final By BTN_CONTINUESHOP = By.id("continue-shopping");

	//// div/div/button[@id='add-to-cart-sauce-labs-bike-light']
	public void addProductToCard() {
		String productName = prop.getProperty("productNameToAdd").toLowerCase();
		String productNameFormat = productName.replaceAll("\\s+", "-");
		Utils.clickElement(By.xpath("// div/div/button[@id='add-to-cart-" + productNameFormat + "']"),
				WaitType.CLICKABLE, "Produc Name Add Button");
		Utils.clickElement(BTN_SHOPPINGCART, WaitType.CLICKABLE, "Shopping Cart");
	}

	public String getCardProductName() {
		return Utils.getText(By.xpath("//div/a/div"), WaitType.PRESENCE, "Added Card Product Name");
	}

	public void removeProductFromCard() {
		String productName = prop.getProperty("productNameToRemove").toLowerCase();
		String productNameFormat = productName.replaceAll("\\s+", "-");
		Utils.clickElement(By.xpath("// div/div/button[@id='add-to-cart-" + productNameFormat + "']"),
				WaitType.CLICKABLE, "Produc Name Add Button");
		Utils.clickElement(BTN_SHOPPINGCART, WaitType.CLICKABLE, "Shopping Cart");
		Utils.clickElement(By.xpath("// div/div/button[@id='remove-" + productNameFormat + "']"), WaitType.CLICKABLE,
				"Produc Name Remove Button");
		Utils.clickElement(BTN_CONTINUESHOP, WaitType.CLICKABLE, "Continue Shopping");
	}

	public String getRemoveProductButtonText() {
		String productName = prop.getProperty("productNameToRemove").toLowerCase();
		String productNameFormat = productName.replaceAll("\\s+", "-");
		return Utils.getText(By.xpath("// div/div/button[@id='add-to-cart-" + productNameFormat + "']"),
				WaitType.PRESENCE, "Product Remove Button");
	}
}
