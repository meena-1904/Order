
package com.retail.ordering.service;

        import com.retail.ordering.entity.Product;
        import com.retail.ordering.repository.ProductRepository;
        import org.springframework.stereotype.Service;

        import java.util.List;

@Service
public class ProductService {

    private ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }
}