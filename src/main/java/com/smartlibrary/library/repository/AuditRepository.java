package com.smartlibrary.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartlibrary.library.entity.AuditLog;

@Repository
public interface AuditRepository extends JpaRepository<AuditLog, Long> {
}
