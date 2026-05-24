package org.example.session9_bai3.controller;

import org.example.session9_bai3.service.InventoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/logs")
public class LogDemoController {

    private final InventoryService inventoryService;

    public LogDemoController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/test3")
    public String testBai3() {

        inventoryService.updateStock("SP001", 10);

        inventoryService.updateStock("SP002", -5);

        return "Đã test Bài 3";
    }
}