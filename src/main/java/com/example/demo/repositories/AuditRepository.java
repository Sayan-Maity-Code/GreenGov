package com.example.demo.repositories;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Audit;
import com.example.demo.models.Enums.AuditStatus;
import com.example.demo.models.Enums.ReportScope;

public interface AuditRepository extends JpaRepository<Audit, Long> {
//	Get all audits belonging to a specific scope (PROJECT, PROGRAM, INCENTIVE, COMPLIANCE) and scope ID, sorted with the newest ones first.
	List<Audit> findByScopeAndScopeIdOrderByOpenedDateDesc(ReportScope scope, Long scopeId);

//	Get all audits assigned to a specific officer, newest first.
	List<Audit> findByOfficerIdOrderByOpenedDateDesc(Long officerId);

//	Get all audits that have a particular status(PLANNED, IN_PROGRESS, COMPLETED), newest first.
	List<Audit> findByStatusOrderByOpenedDateDesc(AuditStatus status);

//	Get all audits opened within a specific date range, newest first.
	List<Audit> findByOpenedDateBetweenOrderByOpenedDateDesc(Instant from, Instant to);

}
