package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.SLA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SLARepository extends JpaRepository<SLA, Long> {
}
