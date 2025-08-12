package com.Cybersoft.SpringBootJpaEx.mapper;

import com.Cybersoft.SpringBootJpaEx.dto.ProductDTO;
import com.Cybersoft.SpringBootJpaEx.entity.Product;
import com.Cybersoft.SpringBootJpaEx.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    private final CategoryService categoryService;

    @Autowired
    public ProductMapper(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public ProductDTO toDTO(Product product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setPrice(product.getPrice());
        productDTO.setCategoryName(product.getCategory() != null ? product.getCategory().getName() : null);
        return productDTO;
    }

    public Product toEntity(ProductDTO productDTO) {
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setCategory(categoryService.getCategoryByName(productDTO.getCategoryName()));
        return product;
    }
}
