package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository repository;

    @Override
    public GrievanceCategory addCategory(GrievanceCategory category) {
        return repository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory updated) {
        return repository.findById(id).map(cat -> {
            cat.setCategoryName(updated.getCategoryName());
            cat.setDescription(updated.getDescription());
            return repository.save(cat);
        }).orElse(null);
    }

    @Override
    public List<GrievanceCategory> searchCategories(String keyword) {
        return repository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}
