package ma.enset.billing_service.repositories;

import ma.enset.billing_service.entities.Bill;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {

    // Load the product items in the same query: they are needed after the transaction ends (JSON)
    @Override
    @EntityGraph(attributePaths = "productItems")
    List<Bill> findAll();

    @EntityGraph(attributePaths = "productItems")
    List<Bill> findByCustomerId(Long customerId);
}
