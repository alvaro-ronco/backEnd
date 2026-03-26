package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.entities.Product;

public interface ProductService {

    Product findById(Long id);
    void save(Product product);
}
