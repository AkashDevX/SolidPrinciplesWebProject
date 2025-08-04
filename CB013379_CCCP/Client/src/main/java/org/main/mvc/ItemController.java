package org.main.mvc;

public class ItemController {
    private Item model;
    private ItemView view;

    public ItemController(Item model, ItemView view) {
        this.model = model;
        this.view = view;
    }

    public void setItemName(String name) {
        model.setName(name);
    }

    public String getItemName() {
        return model.getName();
    }

    public void setItemCode(String code) {
        model.setCode(code);
    }

    public String getItemCode() {
        return model.getCode();
    }

    public void setItemQuantity(int quantity) {
        model.setQuantity(quantity);
    }

    public int getItemQuantity() {
        return model.getQuantity();
    }

    public void setItemPrice(double price) {
        model.setPrice(price);
    }

    public double getItemPrice() {
        return model.getPrice();
    }

    public void updateView() {
        view.printItemDetails(model.getName(), model.getCode(), model.getQuantity(), model.getPrice());
    }
}
