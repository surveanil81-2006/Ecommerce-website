package com.Ecommerce;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class LoginTest {

    private static final String VALID_EMAIL = "admin@gmail.com";
    private static final String VALID_PASSWORD = "12345";

    // Encapsulation & Abstraction: private reference typed to the service interface
    private EcommerceService app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    // Abstraction: encapsulates repeated login attempt and assertion flow
    private void verifyLoginAttempt(String email, String password, boolean expectedSuccess, String message) {
        boolean result = app.login(email, password);
        Assert.assertEquals(result, expectedSuccess);
        System.out.println(message);
    }

    @Test
    public void validLogin() {
        verifyLoginAttempt(VALID_EMAIL, VALID_PASSWORD, true, "Valid Login Passed");
    }

    @Test
    public void invalidLogin() {
        verifyLoginAttempt("wrong@gmail.com", "wrong", false, "Invalid Login Passed");
    }

    @Test
    public void emptyLoginFields() {
        verifyLoginAttempt("", "", false, "Empty Login Validation Passed");
    }

    @Test
    public void verifyLoginStatus() {
        app.login(VALID_EMAIL, VALID_PASSWORD);
        Assert.assertTrue(app.isLoggedIn());
        System.out.println("Login Status Verified");
    }
}