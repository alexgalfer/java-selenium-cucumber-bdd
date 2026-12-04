package com.framework.poms;

import com.framework.models.UserModel;
import org.openqa.selenium.By;

public class POMLogin extends BasePageObject {

    By inputUsername = By.id("user-name");
    By inputPassword = By.id("password");
    By btnLogin = By.id("login-button");


    public void fillCredentials(UserModel user) {
        if (user.getUsuario() != null && !user.getUsuario().isEmpty()) {
            lib.sendKeys(inputUsername, user.getUsuario(), SHORT_TIME);
        }
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            lib.sendKeys(inputPassword, user.getPassword(), SHORT_TIME);
        }
    }

    public void clickLogin() {
        lib.click(btnLogin, SHORT_TIME);
    }

    public void validateErrorMessage(String expectedMessage) {
        By errorLocator = By.xpath("//*[@data-test='error' and contains(., '" + expectedMessage + "')]");
        lib.reportValidation(
                "Se valida el mensaje de error: " + expectedMessage,
                lib.waitForVisibilityOf(errorLocator, SHORT_TIME),
                true
        );
    }

    @Override
    public void assertScreen() {
        lib.reportValidation(
                "Se comprueba que carga la pantalla de Login",
                lib.waitForVisibilityOf(btnLogin, LONG_TIME),
                false
        );
    }
}