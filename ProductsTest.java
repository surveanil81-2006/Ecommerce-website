package com.Ecommerce;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class ProductsTest {

    private static final String AVAILABLE_PRODUCT = "Laptop";
    private static final String SELECTABLE_PRODUCT = "Mobile";
    private static final String UNAVAILABLE_PRODUCT = "Camera";

    // Encapsulation & Abstraction: private reference typed to the service interface
    private EcommerceService app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    // Abstraction: encapsulates repeated product search and assertion logic
    private void verifyProductSearch(String productName, boolean expectedFound, String message) {
        boolean result = app.searchProduct(productName);
        Assert.assertEquals(result, expectedFound);
        System.out.println(message);
    }

    @Test
    public void displayProducts() {
        Assert.assertTrue(app.displayProducts().size() > 0);
        System.out.println("Products Displayed Successfully");
    }

    @Test
    public void searchProduct() {
        verifyProductSearch(AVAILABLE_PRODUCT, true, "Product Search Passed");
    }

    @Test
    public void selectProduct() {
        boolean result = app.selectProduct(SELECTABLE_PRODUCT);
        Assert.assertTrue(result);
        System.out.println("Product Selected Successfully");
    }

    @Test
    public void unavailableProduct() {
        verifyProductSearch(UNAVAILABLE_PRODUCT, false, "Unavailable Product Validation Passed");
    }
}