package ma.enset.billing_service.model;

import lombok.Data;

// Copy of the customer as returned by customer-service (not persisted here)
@Data
public class Customer {
    private Long id;
    private String name;
    private String email;
}
