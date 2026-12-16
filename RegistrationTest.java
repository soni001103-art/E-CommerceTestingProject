package com.first;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class RegistrationTest {

    User user;

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Test: Registration Test Started");

        user = new User("Soni", "soni@gmail.com", "123456");
    }

    @Test
    public void testValidRegistration() {

        Assert.assertTrue(user.registration());

        System.out.println("Valid Registration Successful");
    }

    @Test
    public void testInvalidRegistration() {

        User u = new User("", "sonigmail.com", "123");

        Assert.assertFalse(u.registration());

        System.out.println("Invalid Registration Test Passed");
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Test: Registration Test Completed");
        System.out.println("------------------------------");
    }
}