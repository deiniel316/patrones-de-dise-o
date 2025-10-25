/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class SimpleProduct implements Product {
    private final String sku;
    private final String name;
    private final double price;

    public SimpleProduct(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    @Override public String getSku() { return sku; }
    @Override public String getDescription() { return name; }
    @Override public double getCost() { return price; }
}