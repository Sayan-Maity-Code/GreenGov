package com.example.demo.service;

import java.time.Instant;
import java.util.List;

import com.example.demo.dto.AuditResponseDto;
import com.example.demo.dto.CreateAuditRequest;
import com.example.demo.models.Enums.AuditStatus;
import com.example.demo.models.Enums.ReportScope;

public interface AuditService {
	// Carries the minimum fields required to create a new Audit.
	AuditResponseDto create(CreateAuditRequest request);

	AuditResponseDto getById(Long id);

	List<AuditResponseDto> listByScope(ReportScope scope, Long ScopeId);// PROJECT, PROGRAM, INCENTIVE, COMPLIANCE

	List<AuditResponseDto> listOpenedBetween(Instant from, Instant to);

	// Small, focused update endpoint for a common action.
	AuditResponseDto updateStatus(Long id, AuditStatus status, String updatedBy);// PLANNED, IN_PROGRESS, COMPLETED

	// delete by Id
	void delete(Long id);
}
