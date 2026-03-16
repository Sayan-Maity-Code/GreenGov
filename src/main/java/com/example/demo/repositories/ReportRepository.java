package com.example.demo.repositories;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Enums.ReportScope;
import com.example.demo.models.Enums.ReportStatus;
import com.example.demo.models.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {

	// Fetch all reports that belong to a particular scope (PROJECT, PROGRAM,
	// INCENTIVE, COMPLIANCE) and scope ID, sorted so the newest report comes first
	List<Report> findByScopeAndScopeIdOrderByGeneratedDateDesc(ReportScope scope, Long scopeId);

	// Get all reports created by a specific user through "generatedByUserId" field,
	// newest first.
	List<Report> findByGeneratedByUserIdOrderByGeneratedDateDesc(Long userId);

	// Fetch all reports generated within a date range, newest first.
	List<Report> findByGeneratedDateBetweenOrderByGeneratedDateDesc(Instant from, Instant to);

	// Get all reports that have a particular status enum (GENERATED, FAILED,
	// ARCHIVED), sorted newest first.
	List<Report> findByStatusOrderByGeneratedDateDesc(ReportStatus status);

}
