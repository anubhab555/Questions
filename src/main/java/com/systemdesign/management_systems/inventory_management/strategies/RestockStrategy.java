package com.systemdesign.management_systems.inventory_management.strategies;

public interface RestockStrategy {
    boolean shouldRestock(String productId, int currentQuantity);
    int getRestockQuantity(String productId);
}
