package com.Ecommerce;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class PaymentTest {

    private static final String VALID_EMAIL = "admin@gmail.com";
    private static final String VALID_PASSWORD = "12345";
    private static final String DEFAULT_PRODUCT = "Laptop";

    // Encapsulation & Abstraction: private reference typed to the service interface
    private EcommerceService app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    // Abstraction: encapsulates reusable test setup steps
    private void loginWithDefaultUser() {
        app.login(VALID_EMAIL, VALID_PASSWORD);
    }

    private void selectDefaultProduct() {
        app.selectProduct(DEFAULT_PRODUCT);
    }

    @Test
    public void validPayment() {
        loginWithDefaultUser();
        selectDefaultProduct();
        boolean result = app.payment();
        Assert.assertTrue(result);
        System.out.println("Payment Successful");
    }

    @Test
    public void paymentWithoutLogin() {
        selectDefaultProduct();
        boolean result = app.payment();
        Assert.assertFalse(result);
        System.out.println("Payment Without Login Rejected");
    }

    @Test
    public void paymentWithoutProduct() {
        loginWithDefaultUser();
        boolean result = app.payment();
        Assert.assertFalse(result);
        System.out.println("Payment Without Product Rejected");
    }
}