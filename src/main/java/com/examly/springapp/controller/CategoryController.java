package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductRepo productRepository;

    // ✅ ADD CATEGORY
    @PostMapping
    public Category addCategory(@RequestBody Category category) {
        return categoryService.save(category);
    }

    // ✅ GET ALL CATEGORIES (MUST return 200 OK always)
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAll();
    }
    @GetMapping("/category/{categoryName}")
    public List<Product> getProductsByCategory(@PathVariable String categoryName) {
        return productRepository.findByCategory_CategoryName(categoryName);
    }


    // ✅ GET CATEGORY BY ID
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id) {
        return categoryService.getById(id);
    }
@PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable Long id,
            @RequestBody Category category) {

        Category updated = categoryService.update(id, category);
        return ResponseEntity.ok(updated);
    }

    // ✅ PAGINATION
    @GetMapping("/page/{page}/{size}")
    public Page<Category> getCategoriesWithPagination(@PathVariable int page,
                                                       @PathVariable int size) {
        return categoryService.getPage(page, size);
    }

    // ✅ DELETE CATEGORY
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
    }
}
