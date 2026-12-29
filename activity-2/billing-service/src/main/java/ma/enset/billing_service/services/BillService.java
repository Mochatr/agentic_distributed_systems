package ma.enset.billing_service.services;

import ma.enset.billing_service.entities.Bill;
import ma.enset.billing_service.feign.CustomerRestClient;
import ma.enset.billing_service.feign.ProductRestClient;
import ma.enset.billing_service.repositories.BillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

// Shared by the REST controller and the MCP tools
@Service
@Transactional(readOnly = true)
public class BillService {

    private final BillRepository billRepository;
    private final CustomerRestClient customerRestClient;
    private final ProductRestClient productRestClient;

    public BillService(BillRepository billRepository, CustomerRestClient customerRestClient,
                       ProductRestClient productRestClient) {
        this.billRepository = billRepository;
        this.customerRestClient = customerRestClient;
        this.productRestClient = productRestClient;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public List<Bill> getBillsOfCustomer(Long customerId) {
        return billRepository.findByCustomerId(customerId);
    }

    // The stored ids are enriched with the customer and products fetched from the other services
    public Bill getFullBill(Long id) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Bill " + id + " not found"));
        bill.setCustomer(customerRestClient.getCustomerById(bill.getCustomerId()));
        bill.getProductItems().forEach(item -> item.setProduct(productRestClient.getProductById(item.getProductId())));
        return bill;
    }
}
