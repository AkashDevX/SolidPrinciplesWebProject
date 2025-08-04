package org.main.composite;

import java.util.ArrayList;
import java.util.List;

public class ItemGroup implements InventoryComponent {
    private List<InventoryComponent> items = new ArrayList<>();

    public void addItem(InventoryComponent item) {
        items.add(item);
    }

    public void removeItem(InventoryComponent item) {
        items.remove(item);
    }

    public void displayInfo() {
        for (InventoryComponent item : items) {
            item.displayInfo();
        }
    }
}
