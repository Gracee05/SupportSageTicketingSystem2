package com.example.SupportSageTicketingSystem.model;

import java.util.Arrays;
import java.util.List;

public enum Status {
    NEW(1L, "New"),
    OPEN(2L, "Open"),
    IN_PROGRESS(3L, "In Progress"),
    PENDING(7L, "Pending"),
    RESOLVED(4L, "Resolved"),
    CLOSED(5L, "Closed"),
    REOPENED(6L, "Reopened");

    private final Long id;
    private final String name;

    Status(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static Status fromId(Long id) {
        return Arrays.stream(Status.values())
                .filter(status -> status.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown Status ID: " + id));
    }

    public static Status fromName(String name) {
        return Arrays.stream(Status.values())
                .filter(status -> status.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown Status Name: " + name));
    }

    public static List<Status> getValidTransitions(Status currentStatus) {
        switch (currentStatus) {
            case NEW:
                return Arrays.asList(OPEN, IN_PROGRESS, CLOSED);
            case OPEN:
                return Arrays.asList(IN_PROGRESS, PENDING, RESOLVED, CLOSED);
            case IN_PROGRESS:
                return Arrays.asList(PENDING, RESOLVED, CLOSED);
            case PENDING:
                return Arrays.asList(IN_PROGRESS, RESOLVED, OPEN);
            case RESOLVED:
                return Arrays.asList(CLOSED, REOPENED);
            case CLOSED:
                return Arrays.asList(REOPENED);
            case REOPENED:
                return Arrays.asList(OPEN, IN_PROGRESS);
            default:
                return Arrays.asList();
        }
    }

    public static boolean isValidTransition(Status from, Status to) {
        return getValidTransitions(from).contains(to);
    }
}
