package org.example.bai3;

public interface InventoryRepository {
    int getStock(String foodName);
    double getPrice(String foodName);
    void reduceStock(String foodName, int quantity);
}
