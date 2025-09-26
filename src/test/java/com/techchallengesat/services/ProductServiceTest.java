package com.techchallengesat.services;

import com.techchallengesat.DTOS.ProductRequestDTO;
import com.techchallengesat.DTOS.ProductResponseDTO;
import com.techchallengesat.Models.Product;
import com.techchallengesat.Repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void whenCreateProduct_thenReturnProductResponseDTO() {
        ProductRequestDTO requestDTO = new ProductRequestDTO();
        requestDTO.setName("Test Product");
        requestDTO.setDescription("Test Description");
        requestDTO.setPrice(100.0);

        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName(requestDTO.getName());
        savedProduct.setDescription(requestDTO.getDescription());
        savedProduct.setPrice(requestDTO.getPrice());

        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponseDTO responseDTO = productService.createProduct(requestDTO);

        assertNotNull(responseDTO);
        assertEquals(savedProduct.getId(), responseDTO.getId());
        assertEquals(savedProduct.getName(), responseDTO.getName());
    }
}
