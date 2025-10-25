/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class DiscountDecorator extends ProductDecorator {
    private final double percent;

    public DiscountDecorator(Product delegate, double percent) {
        super(delegate);
        this.percent = percent;
    }

    @Override
    public String getDescription() {
        return delegate.getDescription() + String.format(" -%.0f%%", percent * 100);
    }

    @Override
    public double getCost() {
        return delegate.getCost() * (1 - percent);
    }
}