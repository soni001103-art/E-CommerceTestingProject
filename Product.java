package com.first;

public class Product {

    public String viewProducts() {
        return "Laptop, Mobile, Headphones";
    }

    public boolean searchProduct(String product) {

        if (product == null || product.isEmpty()) {
            return false;
        }

        return viewProducts().toLowerCase()
                .contains(product.toLowerCase());
    }

    public boolean checkAvailability(String product) {

        if (product == null || product.isEmpty()) {
            return false;
        }

        return searchProduct(product);
    }

    public double getProductPrice(String product) {

        if (product == null) {
            return 0;
        }

        if (product.equalsIgnoreCase("Laptop")) {
            return 50000;
        }
        else if (product.equalsIgnoreCase("Mobile")) {
            return 20000;
        }
        else if (product.equalsIgnoreCase("Headphones")) {
            return 2000;
        }
        else {
            return 0;
        }
    }

    public boolean validateProduct(String product) {

        return product != null
                && !product.trim().isEmpty()
                && searchProduct(product);
    }
}