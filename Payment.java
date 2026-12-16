package com.first;

public class Payment {

    public boolean makePayment(double amount) {

        return amount > 0;
    }

    public boolean validateAmount(double amount) {

        return amount > 0;
    }

    public double calculateTotal(double price, int quantity) {

        if (price > 0 && quantity > 0) {
            return price * quantity;
        }

        return 0;
    }

    public boolean validatePaymentMethod(String method) {

        if (method == null || method.isEmpty()) {
            return false;
        }

        return method.equalsIgnoreCase("UPI")
                || method.equalsIgnoreCase("Card")
                || method.equalsIgnoreCase("Cash");
    }

    public String getPaymentStatus(double amount) {

        if (amount > 0) {
            return "SUCCESSFUL";
        }

        return "FAILED";
    }

    public boolean validatePaymentDetails(
            double amount, String method) {

        return validateAmount(amount)
                && validatePaymentMethod(method);
    }
}