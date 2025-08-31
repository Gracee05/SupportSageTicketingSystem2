package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PriorityConverter implements AttributeConverter<Priority, Long> {

    @Override
    public Long convertToDatabaseColumn(Priority priority) {
        return priority == null ? null : priority.getId();
    }

    @Override
    public Priority convertToEntityAttribute(Long id) {
        return id == null ? null : Priority.fromId(id);
    }
}
