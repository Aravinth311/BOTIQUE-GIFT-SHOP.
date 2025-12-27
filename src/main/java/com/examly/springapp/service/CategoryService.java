package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Category;

public interface CategoryService {

    Category save(Category category);

    List<Category> getAll();

    Category getById(Long id);

    Category update(Long id, Category category);

    Page<Category> getPage(int page, int size);

    void delete(Long id);
}
