package com.doan.CCPawVerse.service;

import com.doan.CCPawVerse.dto.ProductDTO;
import com.doan.CCPawVerse.dto.ProductRequest;
import com.doan.CCPawVerse.entity.Category;
import com.doan.CCPawVerse.entity.Product;
import com.doan.CCPawVerse.exception.ResourceNotFoundException;
import com.doan.CCPawVerse.repository.CategoryRepository;
import com.doan.CCPawVerse.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return productRepository.findByActiveTrue(pageable).map(this::convertToDTO);
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return convertToDTO(product);
    }

    public Page<ProductDTO> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryIdAndActiveTrue(categoryId, pageable).map(this::convertToDTO);
    }

    public Page<ProductDTO> getProductsByBrand(String brand, Pageable pageable) {
        return productRepository.findByBrandAndActiveTrue(brand, pageable).map(this::convertToDTO);
    }

    public Page<ProductDTO> filterProducts(Long categoryId, String brand, BigDecimal minPrice,
                                           BigDecimal maxPrice, Pageable pageable) {
        return productRepository.findByFilters(categoryId, brand, minPrice, maxPrice, pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCaseAndActiveTrue(keyword)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<String> getAllBrands() {
        return productRepository.findAllBrands();
    }

    public ProductDTO createProduct(ProductRequest request) {
        Product product = new Product();
        applyRequestToProduct(product, request);
        return convertToDTO(productRepository.save(product));
    }

    public ProductDTO updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        applyRequestToProduct(product, request);
        return convertToDTO(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        product.setActive(false);
        productRepository.save(product);
    }

    private void applyRequestToProduct(Product product, ProductRequest request) {
        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setPrice(request.getPrice());
        product.setOriginalPrice(request.getOriginalPrice());
        product.setDescription(request.getDescription());
        product.setImage(request.getImage());
        product.setImages(request.getImages());
        product.setStock(request.getStock() != null ? request.getStock() : 0);

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + request.getCategoryId()));
            product.setCategory(category);
        }
    }

    private ProductDTO convertToDTO(Product product) {
        Integer discountPercent = null;
        if (product.getOriginalPrice() != null && product.getOriginalPrice().compareTo(BigDecimal.ZERO) > 0) {
            discountPercent = product.getOriginalPrice()
                    .subtract(product.getPrice())
                    .multiply(BigDecimal.valueOf(100))
                    .divide(product.getOriginalPrice(), 0, RoundingMode.HALF_UP)
                    .intValue();
        }

        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .categoryId(product.getCategory() != null ? product.getCategory().getId() : null)
                .categoryName(product.getCategory() != null ? product.getCategory().getName() : null)
                .brand(product.getBrand())
                .price(product.getPrice())
                .originalPrice(product.getOriginalPrice())
                .description(product.getDescription())
                .image(product.getImage())
                .images(product.getImages())
                .stock(product.getStock())
                .rating(product.getRating())
                .sold(product.getSold())
                .discountPercent(discountPercent)
                .build();
    }
}
