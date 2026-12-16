package com.first;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class LogoutTest {

    User user;

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Test: Logout Test Started");

        user = new User("Soni", "soni@gmail.com", "123456");
    }

    @Test
    public void testLogout() {

        Assert.assertTrue(user.logout());

        System.out.println("Logout Successful");
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Test: Logout Test Completed");
        System.out.println("------------------------------");
    }
}