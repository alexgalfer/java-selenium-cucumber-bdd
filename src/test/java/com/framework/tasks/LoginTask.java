package com.framework.tasks;


import com.framework.models.UserModel;
import com.framework.poms.POMLogin;

public class LoginTask {

    private final POMLogin pomLogin = new POMLogin();

    public void loginAs(UserModel user) {
        pomLogin.assertScreen();
        pomLogin.fillCredentials(user);
        pomLogin.clickLogin();
    }
}