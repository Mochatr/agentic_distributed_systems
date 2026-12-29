package ma.enset.customer_service.entities;

import org.springframework.data.rest.core.config.Projection;

// Use with /api/customers?projection=email
@Projection(name = "email", types = Customer.class)
public interface CustomerProjection {
    String getEmail();
}
