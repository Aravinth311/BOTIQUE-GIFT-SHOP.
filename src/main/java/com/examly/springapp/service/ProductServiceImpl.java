package com.examly.springapp.service;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private CategoryRepo categoryRepo;
    @Override
    public Product addProduct(Product product) {
        Long categoryId = product.getCategory().getCategoryId();

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);
        return productRepo.save(product);
    }
    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }
    @Override
    public Product updateProduct(Long id, Product product) {
        Product existing = productRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        // handle category update
        if (product.getCategory() != null) {
            Long categoryId = product.getCategory().getCategoryId();
            Category category = categoryRepo.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            existing.setCategory(category);
        }
        return productRepo.save(existing);
    }
}
