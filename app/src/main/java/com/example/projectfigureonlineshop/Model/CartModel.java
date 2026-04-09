package com.example.projectfigureonlineshop.Model;

public class CartModel {
    private int image;
    private String name;
    private double price;
    private int quantity;
    public CartModel() {}
    public CartModel(int image, String name, double price, int quantity) {
        this.image = image;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }



    public int getImage() { return image; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

