package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.dto.SLADTO;
import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.SLA;
import com.example.SupportSageTicketingSystem.repository.SLARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SLAService {

    @Autowired
    private SLARepository slaRepository;

    // Create SLA
    public SLADTO createSLA(SLADTO slaDTO) {
        SLA sla = new SLA();
        sla.setSlaName(slaDTO.getSlaName());
        sla.setResponseTime(slaDTO.getResponseTime());
        sla.setResolutionTime(slaDTO.getResolutionTime());
        sla.setDescription(slaDTO.getDescription());
        
        SLA savedSLA = slaRepository.save(sla);
        return convertToDTO(savedSLA);
    }

    // Get SLA by ID
    public SLADTO getSLAById(Long id) {
        SLA sla = slaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SLA not found with ID: " + id));
        return convertToDTO(sla);
    }

    // Get All SLAs
    public List<SLADTO> getAllSLAs() {
        List<SLA> slas = slaRepository.findAll();
        return slas.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Update SLA
    public SLADTO updateSLA(Long id, SLADTO slaDTO) {
        SLA existingSLA = slaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SLA not found with ID: " + id));
        
        existingSLA.setSlaName(slaDTO.getSlaName());
        existingSLA.setResponseTime(slaDTO.getResponseTime());
        existingSLA.setResolutionTime(slaDTO.getResolutionTime());
        existingSLA.setDescription(slaDTO.getDescription());
        
        SLA updatedSLA = slaRepository.save(existingSLA);
        return convertToDTO(updatedSLA);
    }

    // Delete SLA
    public void deleteSLA(Long id) {
        if (!slaRepository.existsById(id)) {
            throw new ResourceNotFoundException("SLA not found with ID: " + id);
        }
        slaRepository.deleteById(id);
    }

    // Helper method to convert Entity to DTO
    private SLADTO convertToDTO(SLA sla) {
        return new SLADTO(
            sla.getSlaID(),
            sla.getSlaName(),
            sla.getResponseTime(),
            sla.getResolutionTime(),
            sla.getDescription()
        );
    }
}
