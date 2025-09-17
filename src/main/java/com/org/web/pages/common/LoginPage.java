package com.org.web.pages.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    @FindBy(id = "username") private WebElement usernameField;
    @FindBy(id = "password") private WebElement passwordField;
    @FindBy(id = "login-btn") private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean login(String username, String password) {
        if (usernameField.isDisplayed()){
            usernameField.sendKeys(username);
            passwordField.sendKeys(password);
            loginButton.click();
            return true;
        }
        return false;//check this
    }
}
