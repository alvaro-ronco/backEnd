package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.entities.Product;
import com.daw.quickShip.v2.exceptions.ResourceNotFoundException;
import com.daw.quickShip.v2.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto not found."));
    }

    @Override
    public void save(Product product) {
        productRepository.save(product);
    }
}
