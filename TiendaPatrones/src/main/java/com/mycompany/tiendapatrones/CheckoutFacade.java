/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

public class CheckoutFacade {
    private final Cart cart;
    private final Inventory inventory;
    private final PaymentService payment = new PaymentService();
    private final ReceiptService receipts = new ReceiptService();

    public CheckoutFacade(Cart cart, Inventory inventory) {
        this.cart = cart;
        this.inventory = inventory;
    }

    public String reviewCart() {
        StringBuilder sb = new StringBuilder();
        String currency = AppConfig.getInstance().getCurrency();
        int i = 1;
        for (CartItem item : cart.getItems()) {
            Product p = item.getProduct();
            sb.append(String.format("%d) %s x%d - %s%.2f%n",
                    i++, p.getDescription(), item.getQuantity(),
                    currency, item.getSubtotal()));
        }
        sb.append(String.format("TOTAL: %s%.2f%n", currency, cart.getTotal()));
        return sb.toString();
    }

    public void applyDiscounts(double percent) {
        AppLogger.getInstance().info("Aplicando descuento general: " + (percent * 100) + "%");
    }

    public boolean chargePayment() {
        double totalWithTax = cart.getTotal() * (1 + AppConfig.getInstance().getTaxRate());
        AppLogger.getInstance().info("Total con IVA: Q" + String.format("%.2f", totalWithTax));
        return payment.charge(totalWithTax);
    }

    public boolean updateInventory() {
        for (CartItem item : cart.getItems()) {
            String sku = item.getProduct().getSku();
            if (!inventory.consume(sku, item.getQuantity())) {
                AppLogger.getInstance().error("Stock insuficiente para SKU=" + sku);
                return false;
            }
        }
        return true;
    }

    public String generateAndSendReceipt() throws Exception {
        String content = reviewCart() + "\nGracias por su compra.";
        String path = receipts.generate(content);
        AppLogger.getInstance().info("Recibo generado en: " + path);
        return path;
    }

    public boolean checkout(double globalDiscountPercent) {
        AppLogger.getInstance().info("== Iniciando CHECKOUT ==");
        applyDiscounts(globalDiscountPercent);
        System.out.println(reviewCart());
        if (!updateInventory()) return false;
        if (!chargePayment()) return false;
        try { generateAndSendReceipt(); } catch (Exception e) { return false; }
        AppLogger.getInstance().info("== Checkout COMPLETADO ==");
        return true;
    }
}