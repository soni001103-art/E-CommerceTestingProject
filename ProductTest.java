package com.first;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class ProductTest {

    Product product;

    @BeforeMethod
    public void beforeTest() {

        System.out.println("================================");
        System.out.println("BEFORE TEST: Product Test Started");

        product = new Product();

        System.out.println("Product Module Initialized");
        System.out.println("================================");
    }

    @Test
    public void testViewProducts() {

        String result = product.viewProducts();

        Assert.assertEquals(result, "Laptop, Mobile, Headphones");

        System.out.println("Available Products:");
        System.out.println("1. Laptop");
        System.out.println("2. Mobile");
        System.out.println("3. Headphones");
        System.out.println("Product Display Status: SUCCESSFUL");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testSearchProduct() {

        Assert.assertTrue(product.searchProduct("Laptop"));

        System.out.println("Searched Product: Laptop");
        System.out.println("Product Search Status: SUCCESSFUL");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidProductSearch() {

        Assert.assertFalse(product.searchProduct("Camera"));

        System.out.println("Searched Product: Camera");
        System.out.println("Product Status: NOT AVAILABLE");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testCheckAvailability() {

        Assert.assertTrue(product.checkAvailability("Mobile"));

        System.out.println("Product: Mobile");
        System.out.println("Availability Status: AVAILABLE");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testProductPrice() {

        double price = product.getProductPrice("Laptop");

        Assert.assertEquals(price, 50000.0);

        System.out.println("Product: Laptop");
        System.out.println("Product Price: Rs. " + price);
        System.out.println("Price Status: VERIFIED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidProductPrice() {

        double price = product.getProductPrice("Camera");

        Assert.assertEquals(price, 0.0);

        System.out.println("Product: Camera");
        System.out.println("Product Price: Rs. " + price);
        System.out.println("Price Status: NOT AVAILABLE");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testValidateProduct() {

        Assert.assertTrue(product.validateProduct("Headphones"));

        System.out.println("Product: Headphones");
        System.out.println("Product Validation Status: SUCCESSFUL");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidProductValidation() {

        Assert.assertFalse(product.validateProduct(""));

        System.out.println("Product Name: Empty");
        System.out.println("Product Validation Status: FAILED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @AfterMethod
    public void afterTest() {

        System.out.println("AFTER TEST: Product Test Completed");
        System.out.println("Product Module Execution Finished");
        System.out.println("================================");
    }
}