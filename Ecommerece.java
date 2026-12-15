package com.ecommerce;

public class Ecommerece {

    public boolean login(String username, String password) {
        return username.equals("admin") && password.equals("12345");
    }

    public boolean registration(String name, String email, String password) {
        return !name.isEmpty() && email.contains("@") && password.length() >= 6;
    }

    public String products() {
        return "Laptop, Mobile, Headphones";
    }

    public boolean searchProduct(String product) {
        return products().toLowerCase().contains(product.toLowerCase());
    }

    public boolean payment(double amount) {
        return amount > 0;
    }

    public boolean logout() {
        return true;
    }
}