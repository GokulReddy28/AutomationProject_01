package com.usermanagement.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {

        boolean user = loginpg.checkUserTf();
        Assert.assertTrue(user, "Username field not displayed");

        boolean pass = loginpg.checkPassTf();
        Assert.assertTrue(pass, "Password field not displayed");

        boolean btn = loginpg.checkLoginBtn();
        Assert.assertTrue(btn, "Login button not displayed");

        System.out.println("All elements are displayed ✅");
    }
}
