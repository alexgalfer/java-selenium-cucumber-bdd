package com.framework.poms;

import org.openqa.selenium.By;

public class POMInventory extends BasePageObject {

    By titleProducts = By.cssSelector("[data-test='title']");
    By inventoryContainer = By.id("inventory_container");
    By btnAddBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By badgeCart = By.cssSelector("[data-test='shopping-cart-badge']");


    public void addBackpackToCart() {
        lib.click(btnAddBackpack, SHORT_TIME);
        lib.reportValidation(
                "Se comprueba que el producto se añade al carrito",
                lib.waitForVisibilityOf(badgeCart, SHORT_TIME),
                false
        );
    }

    @Override
    public void assertScreen() {
        boolean isLoaded = lib.waitForVisibilityOf(titleProducts, LONG_TIME)
                && lib.waitForVisibilityOf(inventoryContainer, SHORT_TIME);

        lib.reportValidation(
                "Se comprueba que carga el catálogo de productos",
                isLoaded,
                true
        );
    }
}
