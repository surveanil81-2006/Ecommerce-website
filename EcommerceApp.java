package com.Ecommerce;

import java.util.ArrayList;
import java.util.List;

// Abstraction: defines the high-level contract for e-commerce operations
interface EcommerceService {
    boolean login(String email, String password);
    boolean register(String email, String password);
    List<String> displayProducts();
    boolean searchProduct(String name);
    boolean selectProduct(String name);
    boolean payment();
    boolean logout();
    boolean isLoggedIn();
    boolean isProductSelected();
}

// Abstraction: provides shared template behavior and validation abstractions
abstract class AbstractEcommerceApp implements EcommerceService {

    protected abstract void initializeProducts();

    protected boolean isNullOrEmpty(String value) {
        return value == null || value.isEmpty();
    }

    protected boolean isValidEmail(String email) {
        return !isNullOrEmpty(email) && email.contains("@");
    }
}

public class EcommerceApp extends AbstractEcommerceApp {

    // Encapsulation: private fields restrict direct external access to internal state
    private String registeredEmail = "admin@gmail.com";
    private String registeredPassword = "12345";

    private boolean loggedIn = false;
    private boolean productSelected = false;

    private final ArrayList<String> products = new ArrayList<>();

    public EcommerceApp() {
        initializeProducts();
    }

    @Override
    protected void initializeProducts() {
        products.add("Laptop");
        products.add("Mobile");
        products.add("Headphones");
        products.add("Keyboard");
    }

    // Encapsulation: private helper hides credential matching details
    private boolean matchesCredentials(String email, String password) {
        return !isNullOrEmpty(email)
                && !isNullOrEmpty(password)
                && email.equals(registeredEmail)
                && password.equals(registeredPassword);
    }

    // Login method
    @Override
    public boolean login(String email, String password) {
        if (matchesCredentials(email, password)) {
            loggedIn = true;
            return true;
        }
        return false;
    }

    // Registration method
    @Override
    public boolean register(String email, String password) {
        if (isNullOrEmpty(email) || isNullOrEmpty(password)) {
            return false;
        }

        if (!isValidEmail(email) || registeredEmail.equals(email)) {
            return false;
        }

        registeredEmail = email;
        registeredPassword = password;
        return true;
    }

    // Display products (returns a defensive copy to protect internal list)
    @Override
    public ArrayList<String> displayProducts() {
        return new ArrayList<>(products);
    }

    // Search product
    @Override
    public boolean searchProduct(String name) {
        return !isNullOrEmpty(name) && products.contains(name);
    }

    // Select product
    @Override
    public boolean selectProduct(String name) {
        if (searchProduct(name)) {
            productSelected = true;
            return true;
        }
        return false;
    }

    // Payment method
    @Override
    public boolean payment() {
        return loggedIn && productSelected;
    }

    // Logout method
    @Override
    public boolean logout() {
        if (loggedIn) {
            loggedIn = false;
            productSelected = false;
            return true;
        }
        return false;
    }

    // Controlled read-only state accessors (password remains hidden)
    @Override
    public boolean isLoggedIn() {
        return loggedIn;
    }

    @Override
    public boolean isProductSelected() {
        return productSelected;
    }

    public String getRegisteredEmail() {
        return registeredEmail;
    }
}