package ma.enset.billing_service.model;

import lombok.Data;

// Copy of the product as returned by inventory-service (not persisted here)
@Data
public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
}
