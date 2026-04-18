package com.usermanagement.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // ✅ Correct locators from DOM
    private By usernameTf = By.id("username");
    private By passwordTf = By.id("password"); // assume similar
    private By loginBtn = By.id("button-login-submit");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean checkUserTf() {
        return driver.findElement(usernameTf).isDisplayed();
    }

    public boolean checkPassTf() {
        return driver.findElement(passwordTf).isDisplayed();
    }

    public boolean checkLoginBtn() {
        return driver.findElement(loginBtn).isDisplayed();
    }
}