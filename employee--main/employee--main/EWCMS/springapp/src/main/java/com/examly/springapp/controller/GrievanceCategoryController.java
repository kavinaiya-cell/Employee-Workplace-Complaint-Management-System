package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService service;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(
            @RequestBody GrievanceCategory category) {
        return new ResponseEntity<>(service.addCategory(category),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        return ResponseEntity.ok(service.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(
            @PathVariable Long id) {

        GrievanceCategory category = service.getCategoryById(id);
        return category != null
                ? ResponseEntity.ok(category)
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody GrievanceCategory updated) {

        GrievanceCategory category =
                service.updateCategory(id, updated);

        return category != null
                ? ResponseEntity.ok(category)
                : ResponseEntity.notFound().build();
    }


    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> searchCategories(
            @PathVariable String query) {

        return ResponseEntity.ok(service.searchCategories(query));
    }
}
