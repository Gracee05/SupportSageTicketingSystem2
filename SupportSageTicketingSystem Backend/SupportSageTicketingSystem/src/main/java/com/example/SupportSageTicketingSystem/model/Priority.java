package com.example.SupportSageTicketingSystem.model;

import java.util.Arrays;

public enum Priority {
    LOW(1L, "Low", 24),
    MEDIUM(2L, "Medium", 8),
    HIGH(3L, "High", 4),
    URGENT(5L, "Urgent", 1),
    CRITICAL(4L, "Critical", 2);

    private final Long id;
    private final String name;
    private final Integer slaHours;

    Priority(Long id, String name, Integer slaHours) {
        this.id = id;
        this.name = name;
        this.slaHours = slaHours;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getSlaHours() {
        return slaHours;
    }

    public static Priority fromId(Long id) {
        return Arrays.stream(Priority.values())
                .filter(priority -> priority.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown Priority ID: " + id));
    }

    public static Priority fromName(String name) {
        return Arrays.stream(Priority.values())
                .filter(priority -> priority.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown Priority Name: " + name));
    }

    public static Priority getNextHigher(Priority current) {
        Priority[] values = Priority.values();
        for (int i = 0; i < values.length - 1; i++) {
            if (values[i] == current) {
                return values[i + 1];
            }
        }
        return current; // Already at highest
    }
}
