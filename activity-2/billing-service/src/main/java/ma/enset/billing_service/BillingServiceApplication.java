package ma.enset.billing_service;

import ma.enset.billing_service.entities.Bill;
import ma.enset.billing_service.entities.ProductItem;
import ma.enset.billing_service.feign.CustomerRestClient;
import ma.enset.billing_service.feign.ProductRestClient;
import ma.enset.billing_service.model.Customer;
import ma.enset.billing_service.model.Product;
import ma.enset.billing_service.repositories.BillRepository;
import ma.enset.billing_service.repositories.ProductItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    private static final Logger log = LoggerFactory.getLogger(BillingServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    // Sample bills built from the real customers and products of the other services.
    // Needs customer-service and inventory-service to be running; skipped (with a warning) otherwise.
    @Bean
    @Profile("!test")
    CommandLineRunner start(BillRepository billRepository, ProductItemRepository productItemRepository,
                            CustomerRestClient customerRestClient, ProductRestClient productRestClient) {
        return args -> {
            Collection<Customer> customers;
            Collection<Product> products;
            try {
                customers = customerRestClient.getAllCustomers().getContent();
                products = productRestClient.getAllProducts().getContent();
            } catch (Exception e) {
                log.warn("Sample bills not created: customer-service or inventory-service unreachable ({})", e.getMessage());
                return;
            }
            Random random = new Random();
            customers.forEach(customer -> {
                Bill bill = billRepository.save(Bill.builder()
                        .billingDate(LocalDate.now())
                        .customerId(customer.getId())
                        .build());
                products.forEach(product -> productItemRepository.save(ProductItem.builder()
                        .bill(bill)
                        .productId(product.getId())
                        .quantity(1 + random.nextInt(10))
                        .unitPrice(product.getPrice())
                        .build()));
            });
            log.info("{} sample bills created", billRepository.count());
        };
    }
}
