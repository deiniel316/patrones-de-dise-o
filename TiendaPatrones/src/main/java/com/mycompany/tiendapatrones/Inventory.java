/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

package com.mycompany.tiendapatrones;

import java.util.*;

public class Inventory implements Subject {
    private final Map<String, Integer> stock = new HashMap<>();
    private final List<Observer> observers = new ArrayList<>();

    public void setStock(String sku, int qty) { stock.put(sku, qty); }
    public int getStock(String sku) { return stock.getOrDefault(sku, 0); }

    public boolean consume(String sku, int qty) {
        int current = getStock(sku);
        if (current < qty) return false;
        stock.put(sku, current - qty);
        if (stock.get(sku) == 0) notifyObservers("STOCK_EMPTY", sku);
        return true;
    }

    @Override public void attach(Observer o) { observers.add(o); }
    @Override public void detach(Observer o) { observers.remove(o); }
    @Override public void notifyObservers(String event, Object data) {
        for (Observer o : observers) o.update(event, data);
    }
}