package com.framework.poms;

import com.framework.hooks.ConfigHolder;
import com.framework.hooks.DriverManager;
import org.openqa.selenium.WebDriver;

public abstract class BasePageObject {

    protected WebDriver driver;
    protected WebActions lib;
    protected final int SHORT_TIME = ConfigHolder.get().getTimeoutSeconds("shortTime", 5);
    protected final int LONG_TIME = ConfigHolder.get().getTimeoutSeconds("longTime", 15);

    public BasePageObject() {
        this.driver = DriverManager.getDriver();
        this.lib = new WebActions(this.driver);
    }

    public abstract void assertScreen();
}
