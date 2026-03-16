package com.example.demo.repositories;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.ComplianceRecord;
import com.example.demo.models.Enums.ComplianceResult;
import com.example.demo.models.Enums.ComplianceSubjectType;

public interface ComplianceRecordRepository extends JpaRepository<ComplianceRecord, Long> {
	// Gets all compliance records linked to a specific subject(PROJECT, PROGRAM,
	// INCETIVE), and shows the newest records first.
	List<ComplianceRecord> findBySubjectTypeAndSubjectIdOrderByRecordedDateDesc(ComplianceSubjectType type,
			Long subjectId);

	// Gets all compliance records linked to a specific entity (citizen or
	// business), newest first.
	List<ComplianceRecord> findByEntityIdOrderByRecordedDateDesc(Long entityId);

	// Gets compliance records handled or overseen by a specific compliance manager,
	// newest first.
	List<ComplianceRecord> findByComplianceManagerIdOrderByRecordedDateDesc(Long managerId);

	// Gets all compliance records with a specific result/outcome(PASS, FAIL,
	// NEEDS_REVIEW), newest first.
	List<ComplianceRecord> findByResultOrderByRecordedDateDesc(ComplianceResult result);

	// Gets all compliance records recorded within a certain date/time range, newest
	// first.
	List<ComplianceRecord> findByRecordedDateBetweenOrderByRecordedDateDesc(Instant from, Instant to);

	// For uniqueness checks on reference code (if exists):
	boolean existsByReferenceCode(String referenceCode);

}
