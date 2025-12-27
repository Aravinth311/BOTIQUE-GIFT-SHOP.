package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.exception.WarehouseNotFoundException;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseRepo warehouseRepo;
    
    @PostMapping
    public ResponseEntity<Warehouse> add(@RequestBody Warehouse warehouse) {
        return new ResponseEntity<>(warehouseRepo.save(warehouse), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Warehouse> getAll() {
        return warehouseRepo.findAll();
    }

    @GetMapping("/{id}")
    public Warehouse getById(@PathVariable Long id) {
        return warehouseRepo.findById(id)
                .orElseThrow(() ->
                        new WarehouseNotFoundException("Warehouse not found with id " + id));
    }

    @PutMapping("/{id}")
    public Warehouse update(@PathVariable Long id, @RequestBody Warehouse warehouse) {

        Warehouse old = warehouseRepo.findById(id)
                .orElseThrow(() ->
                        new WarehouseNotFoundException("Warehouse not found with id " + id));

        old.setName(warehouse.getName());
        old.setLocation(warehouse.getLocation());
        return warehouseRepo.save(old);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<?> getByLocation(@PathVariable String location) {

        List<Warehouse> list = warehouseRepo.findByLocation(location);

        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No warehouses found at location: " + location);
        }
        return ResponseEntity.ok(list);
    }
    
    @GetMapping("/location/{location}/name/{name}")
    public List<Warehouse> getByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {

        return warehouseRepo.findByLocationAndName(location, name);
    }

    @GetMapping("/page")
    public Page<Warehouse> getWarehousesByPage(
            @RequestParam int page,
            @RequestParam int size) {

        Pageable pageable = PageRequest.of(page, size);
        return warehouseRepo.findAll(pageable);
    }

    @GetMapping("/page/sort")
    public Page<Warehouse> getWarehousesByPageAndSort(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return warehouseRepo.findAll(pageable);
    }
}



 