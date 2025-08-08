package com.example.crud_operations2.crud_operations2.repository;

import com.example.crud_operations2.crud_operations2.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public List<Product> findAll(){
        return products;
    }
    //Gjetja e produktit sipas id

    public Optional<Product> findById(Long id){
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    //Krijimi i produktiti dhe save

    public Product save(Product product){
        product.setId(nextId++);
        products.add(product);
        return product;
    }
    //Fshirja e nje produkti

    public void deleteById(Long id){
        products.removeIf(p -> p.getId().equals(id));
    }
    //update i nje produkti

    public Product update (Long id, Product updatedProduct){
        return findById(id).map(p ->{
            p.setName(updatedProduct.getName());
            p.setDescription(updatedProduct.getDescription());
            p.setPrice(updatedProduct.getPrice());
            return p;
        }).orElse(null);

    }
}
