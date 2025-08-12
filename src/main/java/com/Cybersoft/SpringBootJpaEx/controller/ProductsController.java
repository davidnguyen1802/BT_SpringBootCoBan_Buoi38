package com.Cybersoft.SpringBootJpaEx.controller;

import com.Cybersoft.SpringBootJpaEx.dto.ProductDTO;
import com.Cybersoft.SpringBootJpaEx.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/products")
public class ProductsController {
    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    public ResponseEntity<?> getAllProducts(@RequestParam int page,
                                                     @RequestParam int size) {
        return ResponseEntity.ok(productService.getAllProducts(page, size));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestParam String name,
                                        @RequestParam BigDecimal price,
                                        @RequestParam String category_name) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setName(name);
        productDTO.setPrice(price);
        productDTO.setCategoryName(category_name);

        boolean isAdded = productService.addProduct(productDTO);
        if (isAdded) {
            return ResponseEntity.ok("Product added successfully");
        } else {
            return ResponseEntity.status(500).body("Failed to add product");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable long id,
                                           @RequestParam(required = false) String name,
                                           @RequestParam(required = false) BigDecimal price,
                                           @RequestParam(required = false) String category_name) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(id);
        productDTO.setName(name);
        productDTO.setPrice(price);
        productDTO.setCategoryName(category_name);

        ProductDTO updatedProduct = productService.updateProduct(productDTO, id);
        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        } else {
            return ResponseEntity.status(404).body("Product not found");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable long id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted) {
            return ResponseEntity.ok("Product deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Product not found");
        }
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<?> searchProducts(@PathVariable String keyword,
                                            @RequestParam int page,
                                            @RequestParam int size) {
        return ResponseEntity.ok(productService.searchProducts(keyword, page, size));
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String categoryName,
                                                   @RequestParam int page,
                                                   @RequestParam int size) {
        return ResponseEntity.ok(productService.getProductsByCategory(categoryName, page, size));
    }
}
