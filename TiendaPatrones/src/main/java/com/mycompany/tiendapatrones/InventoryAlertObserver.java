/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class InventoryAlertObserver implements Observer {
    @Override
    public void update(String event, Object data) {
        if ("STOCK_EMPTY".equals(event) && data instanceof String sku) {
            AppLogger.getInstance().warn("Stock agotado para SKU=" + sku);
            System.out.println("[Observer] ALERTA: Stock agotado de producto " + sku);
        }
    }
}