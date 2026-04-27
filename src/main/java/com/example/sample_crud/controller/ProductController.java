package com.example.sample_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.sample_crud.entity.Product;
import com.example.sample_crud.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }
        @GetMapping
        public List<Product> getProducts(){
            return productService.getProducts();
        }
        @GetMapping("/{id}")
        public Product getProductById(@PathVariable Long id){
            return productService.getProductById(id);
        }
        @PutMapping("/{id}")
        public Product updateProduct(@PathVariable Long id,@RequestBody Product product){
            return productService.updateProduct(id,product);
        }
        @DeleteMapping("/{id}")
        public void deleteProduct(@PathVariable Long id){
            productService.deleteProduct(id);
        }
        
        

        
    
}
