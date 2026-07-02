package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    private List<Grievance> grievances = new ArrayList<>();


    @PostMapping
    public ResponseEntity<?> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Grievance request body is missing");
        }
        grievances.add(grievance);
        return ResponseEntity.status(HttpStatus.CREATED).body(grievance);
    }


    @GetMapping
    public ResponseEntity<?> getAllGrievances() {
        if (grievances.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(grievances);
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Grievance not found with id " + id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGrievance(@PathVariable Long id,
                                             @RequestBody Grievance grievance) {
        return ResponseEntity.ok(grievance);
    }

 
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGrievance(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
}
