package com.daw.quickShip.v2.controllers;

import com.daw.quickShip.v2.entities.Product;
import com.daw.quickShip.v2.servicies.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/producto")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServiceImpl productService;

    @PostMapping
    public void save(@RequestBody Product product) {
        productService.save(product);
    }
}
