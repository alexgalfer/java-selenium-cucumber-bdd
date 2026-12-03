package com.framework.poms;

import org.openqa.selenium.By;

public class POMDemo extends BasePageObject {

    By titulo = By.xpath("//div[@class='login_logo' and normalize-space()='Swag Labs']");

    public POMDemo() {
        super();
    }

    @Override
    public void assertScreen() {
        lib.reportValidation(
                "Se comprueba que carga la pantalla inicial de Swag Labs",
                lib.waitForVisibilityOf(titulo, LONG_TIME),
                true
        );
    }
}