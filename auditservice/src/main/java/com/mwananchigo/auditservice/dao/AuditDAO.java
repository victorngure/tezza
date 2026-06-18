package com.mwananchigo.auditservice.dao;

import com.mwananchigo.auditservice.model.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuditDAO extends JpaRepository<AuditEvent, Long>
{
}
