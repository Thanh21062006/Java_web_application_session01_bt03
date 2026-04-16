package org.example.bai3;

import org.apache.tools.ant.types.spi.Service;

// Khi user gọi món, hệ thống cần:
// (String) → ai gọi
// foodName (String) → món gì (vd: "Mì xào bò")
// quantity (int) → số lượng

// cần có service
// @Service
public class OrderFoodService {
    private final InventoryRepository inventoryRepo;
    private final UserAccountRepository userRepo;

    public OrderFoodService(InventoryRepository inventoryRepo,
                            UserAccountRepository userRepo) {
        this.inventoryRepo = inventoryRepo;
        this.userRepo = userRepo;
    }

    public String orderFood(String username, String foodName, int quantity) {

        int stock = inventoryRepo.getStock(foodName);

        if (stock <= 0) {
            return "Món ăn đã hết!";
        }

        double price = inventoryRepo.getPrice(foodName);
        double total = price * quantity;

        double balance = userRepo.getBalance(username);

        if (balance < total) {
            return "Số dư không đủ!";
        }

        // xử lý
        inventoryRepo.reduceStock(foodName, quantity);
        userRepo.deductBalance(username, total);

        return "Đặt món thành công! Tổng tiền: " + total;
    }
}
