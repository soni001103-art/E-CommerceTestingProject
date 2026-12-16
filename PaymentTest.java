package com.first;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class PaymentTest {

    Payment payment;

    @BeforeMethod
    public void beforeTest() {

        System.out.println("================================");
        System.out.println("BEFORE TEST: Payment Test Started");

        payment = new Payment();

        System.out.println("Payment Module Initialized");
        System.out.println("================================");
    }

    @Test
    public void testValidPayment() {

        double amount = 5000;

        Assert.assertTrue(payment.makePayment(amount));

        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("Payment Validation Status: SUCCESSFUL");
        System.out.println("Transaction Status: NOT PROCESSED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidPayment() {

        double amount = 0;

        Assert.assertFalse(payment.makePayment(amount));

        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("Payment Validation Status: FAILED");
        System.out.println("Reason: Invalid Payment Amount");
        System.out.println("Transaction Status: NOT PROCESSED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testValidateAmount() {

        Assert.assertTrue(payment.validateAmount(2500));

        System.out.println("Payment Amount: Rs. 2500");
        System.out.println("Amount Validation Status: SUCCESSFUL");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidAmount() {

        Assert.assertFalse(payment.validateAmount(-100));

        System.out.println("Payment Amount: Rs. -100");
        System.out.println("Amount Validation Status: FAILED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testCalculateTotal() {

        double total = payment.calculateTotal(2000, 2);

        Assert.assertEquals(total, 4000.0);

        System.out.println("Product Price: Rs. 2000");
        System.out.println("Quantity: 2");
        System.out.println("Total Amount: Rs. " + total);
        System.out.println("Calculation Status: SUCCESSFUL");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidCalculation() {

        double total = payment.calculateTotal(2000, 0);

        Assert.assertEquals(total, 0.0);

        System.out.println("Product Price: Rs. 2000");
        System.out.println("Quantity: 0");
        System.out.println("Total Amount: Rs. " + total);
        System.out.println("Calculation Status: FAILED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testValidPaymentMethod() {

        Assert.assertTrue(payment.validatePaymentMethod("UPI"));

        System.out.println("Payment Method: UPI");
        System.out.println("Payment Method Status: ACCEPTED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidPaymentMethod() {

        Assert.assertFalse(payment.validatePaymentMethod("Cheque"));

        System.out.println("Payment Method: Cheque");
        System.out.println("Payment Method Status: NOT ACCEPTED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testPaymentStatus() {

        String status = payment.getPaymentStatus(5000);

        Assert.assertEquals(status, "SUCCESSFUL");

        System.out.println("Payment Amount: Rs. 5000");
        System.out.println("Payment Validation Status: " + status);
        System.out.println("Transaction Status: NOT PROCESSED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidPaymentStatus() {

        String status = payment.getPaymentStatus(0);

        Assert.assertEquals(status, "FAILED");

        System.out.println("Payment Amount: Rs. 0");
        System.out.println("Payment Validation Status: " + status);
        System.out.println("Transaction Status: NOT PROCESSED");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testValidPaymentDetails() {

        Assert.assertTrue(
                payment.validatePaymentDetails(5000, "UPI"));

        System.out.println("Payment Amount: Rs. 5000");
        System.out.println("Payment Method: UPI");
        System.out.println("Payment Details Status: VALID");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidPaymentDetails() {

        Assert.assertFalse(
                payment.validatePaymentDetails(0, "UPI"));

        System.out.println("Payment Amount: Rs. 0");
        System.out.println("Payment Method: UPI");
        System.out.println("Payment Details Status: INVALID");
        System.out.println("TestNG Test Status: PASSED");
    }

    @AfterMethod
    public void afterTest() {

        System.out.println("AFTER TEST: Payment Test Completed");
        System.out.println("Payment Module Execution Finished");
        System.out.println("================================");
    }
}