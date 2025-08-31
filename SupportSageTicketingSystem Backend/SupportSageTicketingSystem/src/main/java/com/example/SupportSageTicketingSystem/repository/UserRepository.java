package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRoleRoleName(String roleName);
    List<User> findByRoleRoleNameAndIsActiveTrue(String roleName);
}
