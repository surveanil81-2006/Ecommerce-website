package com.Ecommerce;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class LogoutTest {

    private static final String VALID_EMAIL = "admin@gmail.com";
    private static final String VALID_PASSWORD = "12345";

    // Encapsulation & Abstraction: private reference typed to the service interface
    private EcommerceService app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    // Abstraction: hides prerequisite login details behind a helper method
    private void loginWithDefaultUser() {
        app.login(VALID_EMAIL, VALID_PASSWORD);
    }

    @Test
    public void validLogout() {
        loginWithDefaultUser();
        boolean result = app.logout();
        Assert.assertTrue(result);
        System.out.println("Logout Successful");
    }

    @Test
    public void verifyLogoutStatus() {
        loginWithDefaultUser();
        app.logout();
        Assert.assertFalse(app.isLoggedIn());
        System.out.println("Logout Status Verified");
    }

    @Test
    public void logoutWithoutLogin() {
        boolean result = app.logout();
        Assert.assertFalse(result);
        System.out.println("Logout Without Login Rejected");
    }
}