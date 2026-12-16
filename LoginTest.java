package com.first;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class LoginTest {

    User user;

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Test: Login Test Started");

        user = new User("Soni", "soni@gmail.com", "123456");
    }

    @Test
    public void testValidLogin() {

        Assert.assertTrue(user.login("admin", "12345"));

        System.out.println("Valid Login Successful");
    }

    @Test
    public void testInvalidLogin() {

        Assert.assertFalse(user.login("admin", "wrong"));

        System.out.println("Invalid Login Test Passed");
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Test: Login Test Completed");
        System.out.println("------------------------------");
    }
}