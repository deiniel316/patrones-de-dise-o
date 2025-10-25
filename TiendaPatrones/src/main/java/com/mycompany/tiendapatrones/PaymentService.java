/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class PaymentService {
    public boolean charge(double amount) {
        AppLogger.getInstance().info("Procesando pago por Q" + String.format("%.2f", amount));
        // Simulación de pago exitoso
        return true;
    }
}
