package com.systemdesign.management_systems.inventory_management.observers;

import com.systemdesign.management_systems.inventory_management.models.StockMovement;

public interface InventoryObserver {
    public void onStockUpdated(String wareHouseId, String productId, int newQuatity);
    public void onStockMovement(StockMovement movement);
}
