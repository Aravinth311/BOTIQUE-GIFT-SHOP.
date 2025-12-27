package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stock-entries")
public class StockEntryController {

    @PostMapping
    public void addStockEntry() {
    }
}
