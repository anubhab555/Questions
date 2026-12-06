package com.systemdesign.management_systems.inventory_management.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.systemdesign.management_systems.inventory_management.enums.MovementType;

public class StockMovement {
    private static final DateTimeFormatter TIMESTAMP_FORMAT =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Product product;
    private final MovementType type;
    private final int quantity;
    private final String sourceWarehouse;
    private final String destinationWarehouse;
    private final LocalDateTime timestamp;

    public StockMovement(Product product, MovementType type, int quantity,
            String sourceWarehouse, String destinationWarehouse) {
        this(product, type, quantity, sourceWarehouse, destinationWarehouse, LocalDateTime.now());
    }

    public StockMovement(Product product, MovementType type, int quantity, String sourceWarehouse,
            String destinationWarehouse, LocalDateTime timestamp) {
        this.product = product;
        this.type = type;
        this.quantity = quantity;
        this.sourceWarehouse = sourceWarehouse;
        this.destinationWarehouse = destinationWarehouse;
        this.timestamp = timestamp;
    }

    public Product getProduct() {
        return product;
    }

    public MovementType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSourceWarehouse() {
        return sourceWarehouse;
    }

    public String getDestinationWarehouse() {
        return destinationWarehouse;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        sb.append("[").append(timestamp.format(TIMESTAMP_FORMAT)).append("] ");
        sb.append(type).append(": ").append(quantity).append("x ").append(product.getName());

        if (type == MovementType.TRANSFER) {
            sb.append(" from ").append(sourceWarehouse)
              .append(" to ").append(destinationWarehouse);
        } else if (type == MovementType.ADDITION) {
            sb.append(" -> ").append(destinationWarehouse);
        } else {
            sb.append(" <- ").append(sourceWarehouse);
        }

        return sb.toString();
    }
}
