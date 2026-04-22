package com.example.Custmore.controller;

import com.example.Custmore.dto.ChartDataPoint;
import com.example.Custmore.dto.DashboardSummaryResponse;
import com.example.Custmore.dto.RecentActivityResponse;
import com.example.Custmore.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryResponse getSummary(
            @RequestParam(required = false) String dateFrom,
            @RequestParam(required = false) String dateTo,
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) String status) {
        return dashboardService.getSummary(dateFrom, dateTo, clientId, status);
    }

    @GetMapping("/stats")
    public DashboardSummaryResponse getStats() {
        return dashboardService.getSummary(null, null, null, null);
    }

    @GetMapping("/recent-activities")
    public List<RecentActivityResponse> getRecentActivities() {
        return dashboardService.getRecentActivities();
    }

    @GetMapping("/charts/tickets-by-client")
    public List<ChartDataPoint> getTicketsByClient(
            @RequestParam(required = false) String dateFrom,
            @RequestParam(required = false) String dateTo,
            @RequestParam(required = false) String status) {
        return dashboardService.getTicketsByClient(dateFrom, dateTo, status);
    }

    @GetMapping("/charts/tickets-by-module")
    public List<ChartDataPoint> getTicketsByModule(
            @RequestParam(required = false) String dateFrom,
            @RequestParam(required = false) String dateTo,
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) String status) {
        return dashboardService.getTicketsByModule(dateFrom, dateTo, clientId, status);
    }

    @GetMapping("/charts/ticket-activity")
    public List<ChartDataPoint> getTicketActivity(
            @RequestParam(required = false) String dateFrom,
            @RequestParam(required = false) String dateTo,
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) String status) {
        return dashboardService.getTicketActivity(dateFrom, dateTo, clientId, status);
    }

    @GetMapping("/charts/tickets-by-category")
    public List<ChartDataPoint> getTicketsByCategory(
            @RequestParam(required = false) String dateFrom,
            @RequestParam(required = false) String dateTo,
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) String status) {
        return dashboardService.getTicketsByCategory(dateFrom, dateTo, clientId, status);
    }
}
