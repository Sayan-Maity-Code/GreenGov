package com.example.demo.service;

import java.time.Instant;
import java.util.List;

import com.example.demo.dto.ComplianceRecordResponse;
import com.example.demo.dto.CreateComplianceRecordRequest;
import com.example.demo.models.Enums.ComplianceResult;
import com.example.demo.models.Enums.ComplianceSubjectType;

public interface ComplianceRecordService {
	ComplianceRecordResponse create(CreateComplianceRecordRequest request);

	ComplianceRecordResponse getById(Long id);

	List<ComplianceRecordResponse> listBySubject(ComplianceSubjectType subjectType, Long subjectId);

	List<ComplianceRecordResponse> listRecordedBetween(Instant from, Instant to);

	ComplianceRecordResponse updateResult(Long id, ComplianceResult result, String updatedBy);

	void delete(Long id);
}