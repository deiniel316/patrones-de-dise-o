/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class CartTotalObserver implements Observer {
    @Override
    public void update(String event, Object data) {
        if ("CART_TOTAL_CHANGED".equals(event) && data instanceof Double total) {
            String currency = AppConfig.getInstance().getCurrency();
            System.out.println("[Observer] Nuevo total del carrito: " + currency + String.format("%.2f", total));
        }
    }
}