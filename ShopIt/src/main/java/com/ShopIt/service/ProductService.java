package com.ShopIt.service;

//import com.ShopIt.Repository.ProductRepository;
import com.ShopIt.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final long nextId = 1L;


    // TEST SERVICE
    public String checkService() {
        return "ProductService";
    }


//    private final ProductRepository productRepository;

    // Dependency Injection
//    public ProductService(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }


    public List<Product> getAllProducts() {
//        return productRepository.findAll();
        return products;
    }

    //    public Product updateProduct(Long id, Product product) {
//
//
//            Product existingProduct = productRepository.findById(id)
//                    .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
//
//            existingProduct.setName(product.getName());
//            existingProduct.setQuantity(product.getQuantity());
//
//            // 3️⃣ Save updated product
//            S save = productRepository.save(existingProduct);
//            return save;
//        }
    public Product updateProduct(Long id, Product updateProduct) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                product.setName(product.getName());
                product.setQuantity(product.getQuantity());
                return product;
            }
        }
        return null;
        }


    public void deleteProduct(Long id)  {
        products.removeIf(product -> product.getId().equals(id));
    }

}