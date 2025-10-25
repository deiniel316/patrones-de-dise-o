/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers(String event, Object data);
}