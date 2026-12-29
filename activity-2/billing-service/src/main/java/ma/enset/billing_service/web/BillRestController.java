package ma.enset.billing_service.web;

import ma.enset.billing_service.entities.Bill;
import ma.enset.billing_service.feign.CustomerRestClient;
import ma.enset.billing_service.feign.ProductRestClient;
import ma.enset.billing_service.repositories.BillRepository;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
@Transactional(readOnly = true)
public class BillRestController {

    private final BillRepository billRepository;
    private final CustomerRestClient customerRestClient;
    private final ProductRestClient productRestClient;

    public BillRestController(BillRepository billRepository, CustomerRestClient customerRestClient,
                              ProductRestClient productRestClient) {
        this.billRepository = billRepository;
        this.customerRestClient = customerRestClient;
        this.productRestClient = productRestClient;
    }

    @GetMapping
    public List<Bill> bills() {
        return billRepository.findAll();
    }

    // Full bill: the stored ids are enriched with the customer and products fetched from the other services
    @GetMapping("/{id}")
    public Bill bill(@PathVariable Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bill " + id + " not found"));
        bill.setCustomer(customerRestClient.getCustomerById(bill.getCustomerId()));
        bill.getProductItems().forEach(item -> item.setProduct(productRestClient.getProductById(item.getProductId())));
        return bill;
    }
}
