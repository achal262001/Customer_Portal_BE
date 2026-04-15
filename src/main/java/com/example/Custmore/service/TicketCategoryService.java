package com.example.Custmore.service;

import com.example.Custmore.entity.TicketCategory;
import java.util.List;
import java.util.Optional;

public interface TicketCategoryService {
    TicketCategory saveTicketCategory(TicketCategory ticketCategory);
    Optional<TicketCategory> getTicketCategoryById(Long id);
    List<TicketCategory> getAllTicketCategories();
    void deleteTicketCategory(Long id);
}
