package ma.enset.inventory_service.repositories;

import ma.enset.inventory_service.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

// Exposed by Spring Data REST at /api/products
@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> findByQuantityLessThan(int quantity);
}
