/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class GiftWrapDecorator extends ProductDecorator {
    public GiftWrapDecorator(Product delegate) { super(delegate); }

    @Override public String getDescription() {
        return delegate.getDescription() + " + Envoltura";
    }

    @Override public double getCost() { return delegate.getCost() + 5.00; }
}