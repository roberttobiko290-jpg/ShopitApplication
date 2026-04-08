
package com.ShopIt.controller;

import com.ShopIt.model.Product;
import com.ShopIt.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import java.util.List;

//import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    //CONSTRUCTOR INJECTOR
    public ProductController(
            ProductService productService
    ){
        this.productService = productService;
    }


    @GetMapping("/all")
    public String check() {
        return "ProductController is working!";
    }



    @GetMapping("/getProduct")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }


    // UPDATE
    @PutMapping("/{id}")
    public Product updateProduct(
            @RequestBody Product product,
             @PathVariable Long id) {
       //return productService.updateProduct(product);
        return productService.updateProduct(id, product);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }

}
