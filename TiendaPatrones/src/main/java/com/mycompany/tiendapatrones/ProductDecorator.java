/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public abstract class ProductDecorator implements Product {
    protected final Product delegate;
    protected ProductDecorator(Product delegate) { this.delegate = delegate; }

    @Override public String getSku() { return delegate.getSku(); }
    @Override public String getDescription() { return delegate.getDescription(); }
    @Override public double getCost() { return delegate.getCost(); }
}