/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Customer class stores customer details and total bill
 * @author priya
 */
public class Customer {
    
    private int id;
    private String firstName;
    private String lastName;
    private double totalBill;

    public Customer(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.totalBill = 0;
    }

    public void addToBill(double amount) {
        this.totalBill += amount;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (ID: " + id + ") - Total Bill: $" + totalBill;
    }
}