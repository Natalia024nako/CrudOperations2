
package com.example.crud_operations2.crud_operations2.service;

import com.example.crud_operations2.crud_operations2.exceptions.ProductNotFoundException;
import com.example.crud_operations2.crud_operations2.model.Product;
import com.example.crud_operations2.crud_operations2.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> findAll(){
        return productRepository.findAll();

    }
    public Product findbyId(Long id){
        return productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException(id));
    }

    public Product save (Product product){
        if(product.getPrice() <= 0) throw new IllegalArgumentException("Cmimi duhet te jete me i madh se 0.");
        return productRepository.save(product);
    }

    public Product update(Long id, Product product){
        return productRepository.update(id, product);
    }
    public void delete(Long id){
        productRepository.deleteById(id);
    }
   //usht6
    public List<Product> findExpensiveProducts(){
        return findExpensiveProducts().stream()
                .filter(p->p.getPrice() > 100)
                .collect(Collectors.toList());
    }
   //usht 7
    public List<Product> searchByName(String name) {
        return searchByName(name).stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    //usht8

    public double calculateDiscountPrice(double price, double discountPercentage){
        return price * (1 - discountPercentage / 100);
    }

    //usht 13
//    public Map<String, Object> getStats(){
//
//    }



    //usht 14

//    public List<String> getUpperCaseNames(){
//        return getUpperCaseNames().stream()
//    }

}