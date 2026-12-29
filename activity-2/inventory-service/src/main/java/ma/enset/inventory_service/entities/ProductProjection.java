package ma.enset.inventory_service.entities;

import org.springframework.data.rest.core.config.Projection;

// Use with /api/products?projection=fullProduct
@Projection(name = "fullProduct", types = Product.class)
public interface ProductProjection {
    String getId();
    String getName();
    double getPrice();
    int getQuantity();
}
