package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.dto.SLADTO;
import com.example.SupportSageTicketingSystem.service.SLAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slas")
@CrossOrigin(origins = "*")
public class SLAController {

    @Autowired
    private SLAService slaService;

    // Create SLA
    @PostMapping
    public ResponseEntity<SLADTO> createSLA(@RequestBody SLADTO slaDTO) {
        try {
            SLADTO createdSLA = slaService.createSLA(slaDTO);
            return new ResponseEntity<>(createdSLA, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Get SLA by ID
    @GetMapping("/{id}")
    public ResponseEntity<SLADTO> getSLAById(@PathVariable Long id) {
        try {
            SLADTO sla = slaService.getSLAById(id);
            return new ResponseEntity<>(sla, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Get All SLAs
    @GetMapping
    public ResponseEntity<List<SLADTO>> getAllSLAs() {
        try {
            List<SLADTO> slas = slaService.getAllSLAs();
            return new ResponseEntity<>(slas, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Update SLA
    @PutMapping("/{id}")
    public ResponseEntity<SLADTO> updateSLA(@PathVariable Long id, @RequestBody SLADTO slaDTO) {
        try {
            SLADTO updatedSLA = slaService.updateSLA(id, slaDTO);
            return new ResponseEntity<>(updatedSLA, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete SLA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSLA(@PathVariable Long id) {
        try {
            slaService.deleteSLA(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
