package com.example.Custmore.service;

import com.example.Custmore.entity.TicketCategory;
import com.example.Custmore.repository.TicketCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TicketCategoryServiceImpl implements TicketCategoryService {

    @Autowired
    private TicketCategoryRepository ticketCategoryRepository;

    @Override
    public TicketCategory saveTicketCategory(TicketCategory ticketCategory) {
        return ticketCategoryRepository.save(ticketCategory);
    }

    @Override
    public Optional<TicketCategory> getTicketCategoryById(Long id) {
        return ticketCategoryRepository.findById(id);
    }

    @Override
    public List<TicketCategory> getAllTicketCategories() {
        return ticketCategoryRepository.findAll();
    }

    @Override
    public void deleteTicketCategory(Long id) {
        ticketCategoryRepository.deleteById(id);
    }
}
