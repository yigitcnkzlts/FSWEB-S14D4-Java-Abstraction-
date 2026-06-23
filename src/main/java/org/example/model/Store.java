package org.example.model;

public class Store {
    public static void main(String[] args) {
        ProductForSale[] products = {
                new Chocolate("Dark", 5.0, "Rich dark chocolate", 70),
                new Coke("Classic", 3.0, "Refreshing cola", false),
                new Bread("Whole Wheat", 4.0, "Fresh baked bread", true)
        };

        listProducts(products);
    }

    public static void listProducts(ProductForSale[] products) {
        for (ProductForSale product : products) {
            product.showDetails();
        }
    }
}