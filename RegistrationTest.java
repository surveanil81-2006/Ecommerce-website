package com.Ecommerce;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class RegistrationTest {

    private static final String EXISTING_EMAIL = "admin@gmail.com";
    private static final String NEW_EMAIL = "user@gmail.com";
    private static final String DEFAULT_PASSWORD = "12345";

    // Encapsulation & Abstraction: private reference typed to the service interface
    private EcommerceService app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    // Abstraction: encapsulates repeated registration call and assertion flow
    private void verifyRegistration(String email, String password, boolean expectedSuccess, String message) {
        boolean result = app.register(email, password);
        Assert.assertEquals(result, expectedSuccess);
        System.out.println(message);
    }

    @Test
    public void validRegistration() {
        verifyRegistration(NEW_EMAIL, DEFAULT_PASSWORD, true, "Registration Successful");
    }

    @Test
    public void existingEmailRegistration() {
        verifyRegistration(EXISTING_EMAIL, DEFAULT_PASSWORD, false, "Existing Email Validation Passed");
    }

    @Test
    public void invalidEmailRegistration() {
        verifyRegistration("usergmail.com", DEFAULT_PASSWORD, false, "Invalid Email Validation Passed");
    }

    @Test
    public void emptyRegistrationFields() {
        verifyRegistration("", "", false, "Empty Registration Validation Passed");
    }
}