package org.main.composite;

public class Item implements InventoryComponent {
    private String name;
    private int quantity;

    public Item(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public void displayInfo() {
        System.out.println("Item: " + name + ", Quantity: " + quantity);
    }
}
