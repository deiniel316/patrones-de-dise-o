/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class WarrantyDecorator extends ProductDecorator {
    public WarrantyDecorator(Product delegate) {
        super(delegate);
    }

    @Override
    public String getDescription() {
        return delegate.getDescription() + " + Garantía 1 año";
    }

    @Override
    public double getCost() {
        return delegate.getCost() * 1.10; // +10%
    }
}
