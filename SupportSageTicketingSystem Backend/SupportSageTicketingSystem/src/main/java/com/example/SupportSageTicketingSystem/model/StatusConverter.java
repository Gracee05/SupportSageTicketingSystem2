package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StatusConverter implements AttributeConverter<Status, Long> {

    @Override
    public Long convertToDatabaseColumn(Status status) {
        return status == null ? null : status.getId();
    }

    @Override
    public Status convertToEntityAttribute(Long id) {
        return id == null ? null : Status.fromId(id);
    }
}
