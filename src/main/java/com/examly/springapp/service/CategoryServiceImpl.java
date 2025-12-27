package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    public Category save(Category category) {
        return categoryRepo.save(category);
    }

    public List<Category> getAll() {
        return categoryRepo.findAll();
    }

    public Category getById(Long id) {
        return categoryRepo.findById(id).orElse(null);
    }

    public Category update(Long id, Category category) {
        Category old = getById(id);
        old.setCategoryName(category.getCategoryName());
        return categoryRepo.save(old);
    }

    public Page<Category> getPage(int page, int size) {
        return categoryRepo.findAll(PageRequest.of(page, size));
    }

    public void delete(Long id) {
        categoryRepo.deleteById(id);
    }
}
