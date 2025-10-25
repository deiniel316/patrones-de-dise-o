/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendapatrones;

import java.util.*;

public class Main {
    private static final Map<String, Product> catalog = new LinkedHashMap<>();

    public static void main(String[] args) {
        AppLogger.getInstance().info("Aplicación Tienda CLI iniciada");
        Scanner sc = new Scanner(System.in);

        catalog.put("SKU001", new SimpleProduct("SKU001", "Laptop básica", 5000));
        catalog.put("SKU002", new SimpleProduct("SKU002", "Mouse gamer", 150));
        catalog.put("SKU003", new SimpleProduct("SKU003", "Teclado mecánico", 350));

        Inventory inventory = new Inventory();
        inventory.setStock("SKU001", 2);
        inventory.setStock("SKU002", 5);
        inventory.setStock("SKU003", 1);
        inventory.attach(new InventoryAlertObserver());

        Cart cart = new Cart();
        cart.attach(new CartTotalObserver());

        CheckoutFacade facade = new CheckoutFacade(cart, inventory);

        int opt;
        do {
            System.out.println("\n==== TIENDA CLI (Moneda: " + AppConfig.getInstance().getCurrency() + ") ====");
            System.out.println("1) Listar productos");
            System.out.println("2) Agregar al carrito");
            System.out.println("3) Eliminar del carrito");
            System.out.println("4) Ver carrito");
            System.out.println("5) Aplicar DECORATOR");
            System.out.println("6) Checkout");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            opt = leerEntero(sc);

            switch (opt) {
                case 1 -> listarProductos();
                case 2 -> agregarAlCarrito(sc, cart);
                case 3 -> eliminarDelCarrito(sc, cart);
                case 4 -> verCarrito(cart);
                case 5 -> decorarItem(sc, cart);
                case 6 -> realizarCheckout(sc, facade);
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (opt != 0);
    }

    private static int leerEntero(Scanner sc) {
        try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { return -1; }
    }

    private static double leerDouble(Scanner sc) {
        try { return Double.parseDouble(sc.nextLine().trim()); } catch (Exception e) { return -1; }
    }

    private static void listarProductos() {
        System.out.println("\n-- Catálogo --");
        catalog.forEach((sku, p) -> System.out.printf("%s | %s | Q%.2f%n", sku, p.getDescription(), p.getCost()));
    }

    private static void agregarAlCarrito(Scanner sc, Cart cart) {
        listarProductos();
        System.out.print("Ingrese SKU: ");
        String sku = sc.nextLine().trim();
        Product base = catalog.get(sku);
        if (base == null) { System.out.println("SKU inválido"); return; }
        System.out.print("Cantidad: ");
        int qty = leerEntero(sc);
        if (qty <= 0) { System.out.println("Cantidad inválida"); return; }
        cart.addItem(new CartItem(base, qty));
        AppLogger.getInstance().info("Agregado al carrito: " + base.getDescription() + " x" + qty);
    }

    private static void eliminarDelCarrito(Scanner sc, Cart cart) {
        verCarrito(cart);
        System.out.print("Índice a eliminar: ");
        int idx = leerEntero(sc) - 1;
        cart.removeItem(idx);
    }

    private static void verCarrito(Cart cart) {
        System.out.println("\n-- Carrito --");
        int i = 1;
        for (CartItem item : cart.getItems()) {
            System.out.printf("%d) %s x%d = Q%.2f%n", i++, item.getProduct().getDescription(), item.getQuantity(), item.getSubtotal());
        }
        System.out.printf("TOTAL: Q%.2f%n", cart.getTotal());
    }

    private static void decorarItem(Scanner sc, Cart cart) {
        verCarrito(cart);
        System.out.print("Seleccione índice de ítem a decorar: ");
        int idx = leerEntero(sc) - 1;
        if (idx < 0 || idx >= cart.getItems().size()) { System.out.println("Índice inválido"); return; }
        CartItem ci = cart.getItems().get(idx);
        Product p = ci.getProduct();

        System.out.println("Elija decorador: 1) Envoltura +Q5  2) Garantía +10%  3) Descuento %");
        int d = leerEntero(sc);
        switch (d) {
            case 1 -> p = new GiftWrapDecorator(p);
            case 2 -> p = new WarrantyDecorator(p);
            case 3 -> {
                System.out.print("% descuento (ej 15): ");
                double perc = leerDouble(sc)/100.0;
                p = new DiscountDecorator(p, Math.max(0, Math.min(0.9, perc)));
            }
            default -> { System.out.println("Opción inválida"); return; }
        }
        ci.setProduct(p);
        cart.notifyTotal();
        AppLogger.getInstance().info("Decorador aplicado. Nuevo subtotal ítem: Q" + String.format("%.2f", ci.getSubtotal()));
    }

    private static void realizarCheckout(Scanner sc, CheckoutFacade facade) {
        System.out.print("% descuento global (ej 5): ");
        double perc = leerDouble(sc) / 100.0;
        boolean ok = facade.checkout(Math.max(0, Math.min(0.9, perc)));
        System.out.println(ok ? "Compra realizada con éxito." : "No se pudo completar el checkout.");
    }
}