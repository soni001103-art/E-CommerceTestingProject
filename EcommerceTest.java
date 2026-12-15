package com.ecommerce;

import org.testng.Assert;
import org.testng.annotations.Test;

public class EcommerceTest {

    Ecommerece e = new Ecommerece();

    @Test
    public void testValidLogin() {
        Assert.assertTrue(e.login("admin", "12345"));
        System.out.println("Valid Login Successful");
    }

    @Test
    public void testInvalidLogin() {
        Assert.assertFalse(e.login("admin", "wrong"));
        System.out.println("Invalid Login Test Passed");
    }

    @Test
    public void testValidRegistration() {
        Assert.assertTrue(e.registration("Saraswati", "test@gmail.com", "123456"));
        System.out.println("Registration Successful");
    }

    @Test
    public void testInvalidRegistration() {
        Assert.assertFalse(e.registration("", "testgmail.com", "123"));
        System.out.println("Invalid Registration Test Passed");
    }

    @Test
    public void testViewProducts() {
        Assert.assertEquals(e.products(), "Laptop, Mobile, Headphones");
        System.out.println("Products Displayed Successfully");
    }

    @Test
    public void testSearchProduct() {
        Assert.assertTrue(e.searchProduct("Laptop"));
        System.out.println("Product Search Successful");
    }

    @Test
    public void testLogout() {
        Assert.assertTrue(e.logout());
        System.out.println("Logout Successful");
    }
}