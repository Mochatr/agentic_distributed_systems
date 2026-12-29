package ma.enset.customer_service.mcp;

import ma.enset.customer_service.entities.Customer;
import ma.enset.customer_service.repositories.CustomerRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

// Tools exposed to AI agents through MCP. The descriptions are what the LLM reads to decide when to call them.
@Component
public class CustomerTools {

    private final CustomerRepository customerRepository;

    public CustomerTools(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Tool(description = "List all customers with their id, name and email")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Tool(description = "Get one customer by its numeric id")
    public Customer getCustomerById(@ToolParam(description = "The customer id") Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No customer with id " + id));
    }

    @Tool(description = "Find customers whose name contains the given text (case-insensitive)")
    public List<Customer> searchCustomersByName(@ToolParam(description = "Part of the customer name") String name) {
        return customerRepository.findByNameContainingIgnoreCase(name);
    }
}
