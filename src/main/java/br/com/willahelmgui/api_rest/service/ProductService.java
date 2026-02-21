package br.com.willahelmgui.api_rest.service;

import br.com.willahelmgui.api_rest.exception.ProductNotFoundException;
import br.com.willahelmgui.api_rest.model.Product;
import br.com.willahelmgui.api_rest.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    ProductRepository repository;

    Product createProduct(Product product){
        return repository.save(product);
    }

    List<Product> findAllProducts(){
        return repository.findAll();
    }

    Product findById(String uuid){
        return repository.findById(
                UUID.fromString(uuid))
                .orElseThrow(()-> new ProductNotFoundException("Product not found with UUID:" + uuid));
    }

    Product updateProduct(Product product){
        return repository.save(product);
    }

    public void delete(UUID uuid){
        repository.deleteById(uuid);
    }
}
