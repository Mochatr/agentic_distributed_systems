package ma.enset.billing_service.mcp;

import ma.enset.billing_service.entities.Bill;
import ma.enset.billing_service.entities.ProductItem;
import ma.enset.billing_service.services.BillService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

// Tools exposed to AI agents through MCP
@Component
public class BillTools {

    private final BillService billService;

    public BillTools(BillService billService) {
        this.billService = billService;
    }

    @Tool(description = "List all bills: id, billing date, customer id and product items (product id, quantity, unit price)")
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @Tool(description = "List the bills of one customer, given the customer's numeric id")
    public List<Bill> getBillsOfCustomer(@ToolParam(description = "The customer id") Long customerId) {
        return billService.getBillsOfCustomer(customerId);
    }

    @Tool(description = "Get a full bill by id: the customer, each product with its name, quantity and unit price")
    public Bill getBillById(@ToolParam(description = "The bill id") Long id) {
        return billService.getFullBill(id);
    }

    @Tool(description = "Compute the total amount of a bill (sum of quantity x unit price)")
    public double getBillTotal(@ToolParam(description = "The bill id") Long id) {
        return billService.getFullBill(id).getProductItems().stream()
                .mapToDouble(ProductItem::getTotal)
                .sum();
    }
}
