package com.Cybersoft.SpringBootJpaEx.service.imp;

import com.Cybersoft.SpringBootJpaEx.dto.ProductDTO;
import com.Cybersoft.SpringBootJpaEx.mapper.ProductMapper;
import com.Cybersoft.SpringBootJpaEx.repository.ProductRepository;
import com.Cybersoft.SpringBootJpaEx.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImp implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;
    @Override
    public Page<ProductDTO> getAllProducts(int page, int size) {
        return productRepository.findAll(PageRequest.of(page, size))
                .map(productMapper::toDTO);
    }

    @Override
    public boolean addProduct(ProductDTO productDTO){
        try {
            productRepository.save(productMapper.toEntity(productDTO));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
//    @Override
//    public ProductDTO getProductById(long id) {
//        return productRepository.findById(id)
//                .map(ProductMapper::toDTO)
//                .orElse(null);
//    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO, long id) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    if (productDTO.getName() != null) existingProduct.setName(productDTO.getName());
                    if (productDTO.getPrice() != null) existingProduct.setPrice(productDTO.getPrice());
                    return productMapper.toDTO(productRepository.save(existingProduct));
                })
                .orElse(null);
    }

    @Override
    public boolean deleteProduct(long id) {
        try {
            productRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Page<ProductDTO> searchProducts(String keyword, int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable)
                .map(productMapper::toDTO);
    }

    @Override
    public Page<ProductDTO> getProductsByCategory(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByCategoryName(category, pageable)
                .map(productMapper::toDTO);
    }
}
