/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class AppConfig {
    private static volatile AppConfig instance;

    private String currency = "Q";
    private double taxRate = 0.12;
    private String receiptsDir = "src/main/resources/receipts";

    private AppConfig() {}

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) instance = new AppConfig();
            }
        }
        return instance;
    }

    public String getCurrency() { return currency; }
    public double getTaxRate() { return taxRate; }
    public String getReceiptsDir() { return receiptsDir; }
}