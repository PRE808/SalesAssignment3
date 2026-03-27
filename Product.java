/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Product class stores product details and total items sold
 * @author priya
 */
public class Product {
    
    private int id;
    private String name;
    private int totalSold;

    public Product(int id, String name) {
        this.id = id;
        this.name = name;
        this.totalSold = 0;
    }

    public void addSold(int quantity) {
        this.totalSold += quantity;
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ") - Total Sold: " + totalSold;
    }
}
