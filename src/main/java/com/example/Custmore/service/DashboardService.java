package com.example.Custmore.service;

import com.example.Custmore.dto.ChartDataPoint;
import com.example.Custmore.dto.DashboardSummaryResponse;
import com.example.Custmore.dto.RecentActivityResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    public DashboardSummaryResponse getSummary(String dateFrom, String dateTo, Long clientId, String status) {
        return DashboardSummaryResponse.builder()
                .totalTickets(142)
                .openTickets(38)
                .inProgressTickets(24)
                .resolvedTickets(65)
                .closedTickets(15)
                .criticalTickets(9)
                .avgResolutionTimeHours(18.4)
                .totalClients(6)
                .build();
    }

    public List<ChartDataPoint> getTicketsByClient(String dateFrom, String dateTo, String status) {
        return List.of(
                new ChartDataPoint("Client 1", 52),
                new ChartDataPoint("Client 2", 38),
                new ChartDataPoint("Client 3", 27),
                new ChartDataPoint("Client 4", 15),
                new ChartDataPoint("Client 5", 10)
        );
    }

    public List<ChartDataPoint> getTicketsByModule(String dateFrom, String dateTo, Long clientId, String status) {
        return List.of(
                new ChartDataPoint("DPAI", 45),
                new ChartDataPoint("TMS", 33),
                new ChartDataPoint("EDM", 29),
                new ChartDataPoint("DS", 20),
                new ChartDataPoint("Other", 15)
        );
    }

    public List<ChartDataPoint> getTicketActivity(String dateFrom, String dateTo, Long clientId, String status) {
        return List.of(
                new ChartDataPoint("Jan", 18),
                new ChartDataPoint("Feb", 22),
                new ChartDataPoint("Mar", 15),
                new ChartDataPoint("Apr", 30),
                new ChartDataPoint("May", 25),
                new ChartDataPoint("Jun", 19)
        );
    }

    public List<ChartDataPoint> getTicketsByCategory(String dateFrom, String dateTo, Long clientId, String status) {
        return List.of(
                new ChartDataPoint("Bug (Code defect)", 48),
                new ChartDataPoint("Environment issue", 27),
                new ChartDataPoint("Configuration gap", 21),
                new ChartDataPoint("Performance issue", 12),
                new ChartDataPoint("Data issue", 10),
                new ChartDataPoint("Other", 24)
        );
    }

    public List<RecentActivityResponse> getRecentActivities() {
        return List.of(
                RecentActivityResponse.builder()
                        .ticketId(14L)
                        .ticketTitle("Transaction Logs Missing Data for PIM Filter")
                        .action("Status changed to In Progress")
                        .performedBy("Aniket")
                        .timestamp("2026-04-21T10:30:00")
                        .build(),
                RecentActivityResponse.builder()
                        .ticketId(8L)
                        .ticketTitle("Complete Loading Fails in TMS")
                        .action("Ticket assigned to Shyam")
                        .performedBy("Admin")
                        .timestamp("2026-04-21T09:15:00")
                        .build(),
                RecentActivityResponse.builder()
                        .ticketId(13L)
                        .ticketTitle("Budget Upload Shows Error Without Error File")
                        .action("Comment added")
                        .performedBy("Hershita")
                        .timestamp("2026-04-20T16:45:00")
                        .build(),
                RecentActivityResponse.builder()
                        .ticketId(9L)
                        .ticketTitle("Personnel Master Upload Fails with Network Error")
                        .action("Status changed to Resolved")
                        .performedBy("Nikita")
                        .timestamp("2026-04-20T14:00:00")
                        .build()
        );
    }
}
