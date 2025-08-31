package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.model.Priority;
import com.example.SupportSageTicketingSystem.model.Status;
import com.example.SupportSageTicketingSystem.model.Ticket;
import com.example.SupportSageTicketingSystem.repository.TicketRepository;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import com.example.SupportSageTicketingSystem.repository.CategoryRepository;
import com.example.SupportSageTicketingSystem.repository.DepartmentRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final DepartmentRepository departmentRepository;

    public DashboardServiceImpl(TicketRepository ticketRepository, UserRepository userRepository,
                              CategoryRepository categoryRepository, DepartmentRepository departmentRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Map<String, Object> getDashboardMetrics(LocalDate startDate, LocalDate endDate, Long departmentId, Long technicianId) {
        Map<String, Object> metrics = new HashMap<>();
        
        // Set default date range if not provided
        if (startDate == null) {
            startDate = LocalDate.now().minusDays(30);
        }
        if (endDate == null) {
            endDate = LocalDate.now();
        }
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        // Get total tickets in date range
        long totalTickets = ticketRepository.countByCreationDateBetween(startDateTime, endDateTime);
        long openTickets = ticketRepository.countByStatusAndCreationDateBetween(Status.OPEN, startDateTime, endDateTime);
        long inProgressTickets = ticketRepository.countByStatusAndCreationDateBetween(Status.IN_PROGRESS, startDateTime, endDateTime);
        long resolvedTickets = ticketRepository.countByStatusAndCreationDateBetween(Status.RESOLVED, startDateTime, endDateTime);
        long closedTickets = ticketRepository.countByStatusAndCreationDateBetween(Status.CLOSED, startDateTime, endDateTime);
        
        // Get priority distribution
        long highPriorityTickets = ticketRepository.countByPriorityAndCreationDateBetween(Priority.HIGH, startDateTime, endDateTime);
        long criticalTickets = ticketRepository.countByPriorityAndCreationDateBetween(Priority.CRITICAL, startDateTime, endDateTime);
        
        // Calculate SLA breaches
        long slaBreachedTickets = ticketRepository.countBySlaBreached(LocalDateTime.now());
        
        metrics.put("totalTickets", totalTickets);
        metrics.put("openTickets", openTickets);
        metrics.put("inProgressTickets", inProgressTickets);
        metrics.put("resolvedTickets", resolvedTickets);
        metrics.put("closedTickets", closedTickets);
        metrics.put("highPriorityTickets", highPriorityTickets);
        metrics.put("criticalTickets", criticalTickets);
        metrics.put("slaBreachedTickets", slaBreachedTickets);
        metrics.put("resolutionRate", totalTickets > 0 ? (double) (resolvedTickets + closedTickets) / totalTickets * 100 : 0);
        metrics.put("dateRange", Map.of("start", startDate.toString(), "end", endDate.toString()));
        
        return metrics;
    }

    @Override
    public Map<String, Object> getTicketsByStatus(LocalDate startDate, LocalDate endDate) {
        Map<String, Object> statusData = new HashMap<>();
        
        if (startDate == null) startDate = LocalDate.now().minusDays(30);
        if (endDate == null) endDate = LocalDate.now();
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        Map<String, Long> statusCounts = new HashMap<>();
        for (Status status : Status.values()) {
            long count = ticketRepository.countByStatusAndCreationDateBetween(status, startDateTime, endDateTime);
            statusCounts.put(status.getName(), count);
        }
        
        statusData.put("statusCounts", statusCounts);
        statusData.put("totalTickets", statusCounts.values().stream().mapToLong(Long::longValue).sum());
        
        return statusData;
    }

    @Override
    public Map<String, Object> getTicketsByPriority(LocalDate startDate, LocalDate endDate) {
        Map<String, Object> priorityData = new HashMap<>();
        
        if (startDate == null) startDate = LocalDate.now().minusDays(30);
        if (endDate == null) endDate = LocalDate.now();
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        Map<String, Long> priorityCounts = new HashMap<>();
        for (Priority priority : Priority.values()) {
            long count = ticketRepository.countByPriorityAndCreationDateBetween(priority, startDateTime, endDateTime);
            priorityCounts.put(priority.getName(), count);
        }
        
        priorityData.put("priorityCounts", priorityCounts);
        priorityData.put("totalTickets", priorityCounts.values().stream().mapToLong(Long::longValue).sum());
        
        return priorityData;
    }

    @Override
    public Map<String, Object> getSlaPerformance(LocalDate startDate, LocalDate endDate, Long departmentId) {
        Map<String, Object> slaData = new HashMap<>();
        
        if (startDate == null) startDate = LocalDate.now().minusDays(30);
        if (endDate == null) endDate = LocalDate.now();
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        // Get tickets in date range
        List<Ticket> tickets = ticketRepository.findByCreationDateBetween(startDateTime, endDateTime);
        
        if (departmentId != null) {
            tickets = tickets.stream()
                    .filter(ticket -> ticket.getDepartment().getDepartmentID().equals(departmentId))
                    .collect(Collectors.toList());
        }
        
        long totalTickets = tickets.size();
        long slaBreachedTickets = tickets.stream()
                .filter(this::isSlaBreached)
                .count();
        
        double slaComplianceRate = totalTickets > 0 ? (double) (totalTickets - slaBreachedTickets) / totalTickets * 100 : 0;
        
        slaData.put("totalTickets", totalTickets);
        slaData.put("slaBreachedTickets", slaBreachedTickets);
        slaData.put("slaComplianceRate", slaComplianceRate);
        slaData.put("dateRange", Map.of("start", startDate.toString(), "end", endDate.toString()));
        
        return slaData;
    }

    @Override
    public Map<String, Object> getTechnicianWorkload(Long departmentId) {
        Map<String, Object> workloadData = new HashMap<>();
        
        List<Object[]> technicianWorkloads = ticketRepository.getTechnicianWorkload(departmentId);
        
        List<Map<String, Object>> workloadList = technicianWorkloads.stream()
                .map(row -> {
                    Map<String, Object> workload = new HashMap<>();
                    workload.put("technicianId", row[0]);
                    workload.put("technicianName", row[1]);
                    workload.put("totalTickets", row[2]);
                    workload.put("openTickets", row[3]);
                    workload.put("inProgressTickets", row[4]);
                    workload.put("resolvedTickets", row[5]);
                    return workload;
                })
                .collect(Collectors.toList());
        
        workloadData.put("technicianWorkloads", workloadList);
        workloadData.put("totalTechnicians", workloadList.size());
        
        return workloadData;
    }

    @Override
    public Map<String, Object> getTrendingCategories(LocalDate startDate, LocalDate endDate) {
        Map<String, Object> categoryData = new HashMap<>();
        
        if (startDate == null) startDate = LocalDate.now().minusDays(30);
        if (endDate == null) endDate = LocalDate.now();
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        List<Object[]> categoryCounts = ticketRepository.getCategoryCounts(startDateTime, endDateTime);
        
        List<Map<String, Object>> trendingCategories = categoryCounts.stream()
                .map(row -> {
                    Map<String, Object> category = new HashMap<>();
                    category.put("categoryId", row[0]);
                    category.put("categoryName", row[1]);
                    category.put("ticketCount", row[2]);
                    return category;
                })
                .sorted((a, b) -> Long.compare((Long) b.get("ticketCount"), (Long) a.get("ticketCount")))
                .limit(10)
                .collect(Collectors.toList());
        
        categoryData.put("trendingCategories", trendingCategories);
        categoryData.put("dateRange", Map.of("start", startDate.toString(), "end", endDate.toString()));
        
        return categoryData;
    }

    @Override
    public Map<String, Object> getPersonalMetrics(Long userId, LocalDate startDate, LocalDate endDate) {
        Map<String, Object> personalData = new HashMap<>();
        
        if (startDate == null) startDate = LocalDate.now().minusDays(30);
        if (endDate == null) endDate = LocalDate.now();
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        // Get tickets assigned to user
        long assignedTickets = ticketRepository.countByTechnicianUserIDAndCreationDateBetween(userId, startDateTime, endDateTime);
        long resolvedTickets = ticketRepository.countByTechnicianUserIDAndStatusAndCreationDateBetween(userId, Status.RESOLVED, startDateTime, endDateTime);
        long closedTickets = ticketRepository.countByTechnicianUserIDAndStatusAndCreationDateBetween(userId, Status.CLOSED, startDateTime, endDateTime);
        
        // Calculate average resolution time
        List<Ticket> resolvedUserTickets = ticketRepository.findByTechnicianUserIDAndStatusInAndCreationDateBetween(
                userId, Arrays.asList(Status.RESOLVED, Status.CLOSED), startDateTime, endDateTime);
        
        double avgResolutionHours = resolvedUserTickets.stream()
                .mapToLong(ticket -> ChronoUnit.HOURS.between(ticket.getCreationDate(), ticket.getLastUpdated()))
                .average()
                .orElse(0.0);
        
        personalData.put("assignedTickets", assignedTickets);
        personalData.put("resolvedTickets", resolvedTickets);
        personalData.put("closedTickets", closedTickets);
        personalData.put("totalResolved", resolvedTickets + closedTickets);
        personalData.put("resolutionRate", assignedTickets > 0 ? (double) (resolvedTickets + closedTickets) / assignedTickets * 100 : 0);
        personalData.put("avgResolutionHours", avgResolutionHours);
        personalData.put("dateRange", Map.of("start", startDate.toString(), "end", endDate.toString()));
        
        return personalData;
    }

    @Override
    public Map<String, Object> getDepartmentPerformance(LocalDate startDate, LocalDate endDate) {
        Map<String, Object> deptData = new HashMap<>();
        
        if (startDate == null) startDate = LocalDate.now().minusDays(30);
        if (endDate == null) endDate = LocalDate.now();
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        List<Object[]> deptPerformance = ticketRepository.getDepartmentPerformance(startDateTime, endDateTime);
        
        List<Map<String, Object>> performanceList = deptPerformance.stream()
                .map(row -> {
                    Map<String, Object> performance = new HashMap<>();
                    performance.put("departmentId", row[0]);
                    performance.put("departmentName", row[1]);
                    performance.put("totalTickets", row[2]);
                    performance.put("resolvedTickets", row[3]);
                    performance.put("avgResolutionHours", row[4]);
                    return performance;
                })
                .collect(Collectors.toList());
        
        deptData.put("departmentPerformance", performanceList);
        deptData.put("dateRange", Map.of("start", startDate.toString(), "end", endDate.toString()));
        
        return deptData;
    }

    @Override
    public Map<String, Object> getOverdueTickets(Long departmentId, Long technicianId) {
        Map<String, Object> overdueData = new HashMap<>();
        
        List<Ticket> overdueTickets = ticketRepository.findOverdueTickets(LocalDateTime.now());
        
        if (departmentId != null) {
            overdueTickets = overdueTickets.stream()
                    .filter(ticket -> ticket.getDepartment().getDepartmentID().equals(departmentId))
                    .collect(Collectors.toList());
        }
        
        if (technicianId != null) {
            overdueTickets = overdueTickets.stream()
                    .filter(ticket -> ticket.getTechnician() != null && 
                            ticket.getTechnician().getUserID().equals(technicianId))
                    .collect(Collectors.toList());
        }
        
        long totalOverdue = overdueTickets.size();
        long criticalOverdue = overdueTickets.stream()
                .filter(ticket -> ticket.getPriority() == Priority.CRITICAL || ticket.getPriority() == Priority.HIGH)
                .count();
        
        overdueData.put("totalOverdueTickets", totalOverdue);
        overdueData.put("criticalOverdueTickets", criticalOverdue);
        overdueData.put("overdueTickets", overdueTickets.stream()
                .map(ticket -> Map.of(
                        "ticketId", ticket.getTicketID(),
                        "subject", ticket.getSubject(),
                        "priority", ticket.getPriority().getName(),
                        "status", ticket.getStatus().getName(),
                        "hoursOverdue", ChronoUnit.HOURS.between(ticket.getDueDate(), LocalDateTime.now())
                ))
                .collect(Collectors.toList()));
        
        return overdueData;
    }

    @Override
    public Map<String, Object> getRecentActivity(int limit) {
        Map<String, Object> activityData = new HashMap<>();
        
        PageRequest pageRequest = PageRequest.of(0, limit);
        List<Ticket> recentTickets = ticketRepository.findTopByOrderByLastUpdatedDesc(pageRequest);
        
        List<Map<String, Object>> activities = recentTickets.stream()
                .map(ticket -> {
                    Map<String, Object> activity = new HashMap<>();
                    activity.put("ticketId", ticket.getTicketID());
                    activity.put("subject", ticket.getSubject());
                    activity.put("status", ticket.getStatus().getName());
                    activity.put("priority", ticket.getPriority().getName());
                    activity.put("lastUpdated", ticket.getLastUpdated());
                    activity.put("technicianName", ticket.getTechnician() != null ? 
                            ticket.getTechnician().getFirstName() + " " + ticket.getTechnician().getLastName() : "Unassigned");
                    return activity;
                })
                .collect(Collectors.toList());
        
        activityData.put("recentActivities", activities);
        activityData.put("totalActivities", activities.size());
        
        return activityData;
    }

    private boolean isSlaBreached(Ticket ticket) {
        if (ticket.getDueDate() == null) return false;
        return LocalDateTime.now().isAfter(ticket.getDueDate());
    }
}
