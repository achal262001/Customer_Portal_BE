package com.example.Custmore.dto;

import com.example.Custmore.entity.Category;
import com.example.Custmore.entity.Environment;
import com.example.Custmore.entity.Severity;
import com.example.Custmore.entity.TicketStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TicketLookupsResponse {
    private List<Environment> environments;
    private List<Category> categories;
    private List<Severity> severities;
    private List<TicketStatus> ticketStatuses;
    private List<com.example.Custmore.entity.Module> modules;
}
