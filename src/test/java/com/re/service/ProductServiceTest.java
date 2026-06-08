package com.re.service;

import com.re.exception.ResourceNotFoundException;
import com.re.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @InjectMocks
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void getAll_ReturnsNonEmptyList() {
        Product p = new Product(null, "Laptop", 1000.0, 5);
        productService.addProduct(p);

        List<Product> result = productService.getAllProducts();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void getById_Found_ReturnsProduct() {
        Product p = new Product(null, "Mouse", 20.0, 10);
        Product saved = productService.addProduct(p);

        Product result = productService.getProductById(saved.getId());

        assertNotNull(result);
        assertEquals(saved.getId(), result.getId());
    }

    @Test
    void getById_NotFound_ThrowsException() {
        assertThrows(ResourceNotFoundException.class, () -> {
            productService.getProductById(99L);
        });
    }

    @Test
    void addProduct_Success_IdGenerated() {
        Product p = new Product(null, "Keyboard", 50.0, 2);

        Product result = productService.addProduct(p);

        assertNotNull(result.getId());
        assertEquals("Keyboard", result.getName());
    }

    @Test
    void deleteProduct_Success_SizeDecreases() {
        Product p = new Product(null, "Monitor", 200.0, 3);
        Product saved = productService.addProduct(p);
        assertEquals(1, productService.getAllProducts().size());

        productService.deleteProduct(saved.getId());

        assertEquals(0, productService.getAllProducts().size());
    }
}
