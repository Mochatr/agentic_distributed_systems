package ma.enset.inventory_service.mcp;

import ma.enset.inventory_service.entities.Product;
import ma.enset.inventory_service.repositories.ProductRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

// Tools exposed to AI agents through MCP
@Component
public class ProductTools {

    private final ProductRepository productRepository;

    public ProductTools(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Tool(description = "List all products with their id, name, price and quantity in stock")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Tool(description = "Get one product by its id (a UUID)")
    public Product getProductById(@ToolParam(description = "The product id") String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No product with id " + id));
    }

    @Tool(description = "List the products whose quantity in stock is lower than the given threshold")
    public List<Product> getLowStockProducts(@ToolParam(description = "Stock threshold") int threshold) {
        return productRepository.findByQuantityLessThan(threshold);
    }
}
