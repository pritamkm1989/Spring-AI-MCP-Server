package org.pkm.mcp;

import org.pkm.entity.Product;
import org.pkm.service.ProductService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ProductTools2 {

    private final ProductService service;

    public ProductTools2(ProductService service) {
        this.service = service;
    }

    @Tool(name = "create_product", description = "Create a new product and return the saved product")
    public Product create(
            @ToolParam(description = "Name of the product") String name,
            @ToolParam(description = "Description of the product", required = false) String description,
            @ToolParam(description = "Price of the product") BigDecimal price) {
        return service.create(name, description, price);
    }

    @Tool(name = "list_products", description = "List all products")
    public List<Product> listProducts() {
        return service.findAll();
    }

    @Tool(name = "get_product", description = "Get a single product by its id")
    public Product getProduct(@ToolParam(description = "Id of the product") Long id) {
        return service.findById(id);
    }

    @Tool(name = "update_product", description = "Update an existing product and return the updated product")
    public Product updateProduct(
            @ToolParam(description = "Id of the product") Long id,
            @ToolParam(description = "New name", required = false) String name,
            @ToolParam(description = "New description", required = false) String description,
            @ToolParam(description = "New price", required = false) BigDecimal price) {
        return service.update(id, name, description, price);
    }

    @Tool(name = "delete_product", description = "Delete a product by its id")
    public String deleteProduct(@ToolParam(description = "Id of the product") Long id) {
        service.delete(id);
        return "Product " + id + " deleted";
    }
}
