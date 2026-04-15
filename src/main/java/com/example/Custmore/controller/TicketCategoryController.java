package com.example.Custmore.controller;

import com.example.Custmore.entity.TicketCategory;
import com.example.Custmore.service.TicketCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ticket-categories")
public class TicketCategoryController {

    @Autowired
    private TicketCategoryService ticketCategoryService;

    @PostMapping
    public TicketCategory createTicketCategory(@RequestBody TicketCategory ticketCategory) {
        return ticketCategoryService.saveTicketCategory(ticketCategory);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketCategory> getTicketCategoryById(@PathVariable Long id) {
        return ticketCategoryService.getTicketCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<TicketCategory> getAllTicketCategories() {
        return ticketCategoryService.getAllTicketCategories();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketCategory> updateTicketCategory(@PathVariable Long id, @RequestBody TicketCategory ticketCategoryDetails) {
        return ticketCategoryService.getTicketCategoryById(id)
                .map(ticketCategory -> {
                    // Add fields to update here
                    ticketCategory.setName(ticketCategoryDetails.getName());
                    ticketCategory.setDescription(ticketCategoryDetails.getDescription());
                    return ResponseEntity.ok(ticketCategoryService.saveTicketCategory(ticketCategory));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicketCategory(@PathVariable Long id) {
        return ticketCategoryService.getTicketCategoryById(id)
                .map(ticketCategory -> {
                    ticketCategoryService.deleteTicketCategory(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
