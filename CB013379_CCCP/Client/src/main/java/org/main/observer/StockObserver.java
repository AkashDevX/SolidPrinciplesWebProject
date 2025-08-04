package org.main.observer;

public class StockObserver implements Observer {
    private Stock stock;

    public StockObserver(Stock stock) {
        this.stock = stock;
        stock.addObserver(this);
    }

    public void update() {
        System.out.println("Stock updated: " + stock.getQuantity());
    }
}
