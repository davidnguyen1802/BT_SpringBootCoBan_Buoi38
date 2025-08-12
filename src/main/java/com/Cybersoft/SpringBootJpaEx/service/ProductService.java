package com.Cybersoft.SpringBootJpaEx.service;

import com.Cybersoft.SpringBootJpaEx.dto.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ProductService {
    Page<ProductDTO> getAllProducts(int page, int size);
    boolean addProduct(ProductDTO productDTO);
    ProductDTO updateProduct(ProductDTO productDTO, long id);
//    ProductDTO getProductById(long id);
    boolean deleteProduct(long id);
    Page<ProductDTO> searchProducts(String keyword, int page, int size);
    Page<ProductDTO> getProductsByCategory(String category, int page, int size);
}
