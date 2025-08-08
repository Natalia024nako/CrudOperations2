package com.example.crud_operations2.crud_operations2.controller;

import com.example.crud_operations2.crud_operations2.dto.ProductDto;
import com.example.crud_operations2.crud_operations2.model.Product;
import com.example.crud_operations2.crud_operations2.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService){
        this.productService = productService;
    }
     //endpoint per te marr te gjitha produktet
    @GetMapping
    public List<Product> getAll(){
   return productService.findAll();
    }
    @PostMapping
    public Product create (@RequestBody @Valid ProductDto dto){
        // RequestBody tregon qe argumeneti DTO vjen nga body i kerkeses HTTP
        //@Valid -> aktivizon validime te deklaruara ne klasen productDto

        Product product = new Product(null, dto.getName(), " ", dto.getPrice());
        //id esht null sepse do te gjenerohet nga repository i vendosur

        return productService.save(product);
    }
    @GetMapping("/expensive")
    public List<Product> getExpensiveProducts(){
        return productService.findExpensiveProducts();
    }

    @GetMapping("/search")
    public List<Product> searchProductByName(@RequestBody String name){
        return productService.searchByName(name);
    }
}
