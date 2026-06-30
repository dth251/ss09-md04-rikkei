package com.example.warehouseservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WarehouseController {

    private static final Logger log = LoggerFactory.getLogger(WarehouseController.class);

    @GetMapping("/warehouse/check")
    public String checkInventory(@RequestParam String id) {
        log.info("Checking inventory in central warehouse for medicine ID: {}", id);
        return "Central Warehouse: Medicine " + id + " is IN STOCK (Quantity: 150)";
    }
}
