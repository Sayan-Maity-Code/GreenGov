package com.example.demo.controllers;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ComplianceRecordResponse;
import com.example.demo.dto.CreateComplianceRecordRequest;
import com.example.demo.models.Enums.ComplianceResult;
import com.example.demo.models.Enums.ComplianceSubjectType;
import com.example.demo.models.Enums.ReportScope;
import com.example.demo.service.AuditService;
import com.example.demo.service.ComplianceRecordService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/compliance-records")
@RequiredArgsConstructor
@Validated
public class ComplianceRecordController {

	private final ComplianceRecordService complianceService;
	private final AuditService auditService;

	@PostMapping
	public ResponseEntity<ComplianceRecordResponse> create(@Valid @RequestBody CreateComplianceRecordRequest request) {
		return ResponseEntity.ok(complianceService.create(request));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ComplianceRecordResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(complianceService.getById(id));
	}

	// e.g. /api/compliance-records/search?subjectType=PROGRAM&subjectId=42
	@GetMapping("/search")
	public ResponseEntity<List<ComplianceRecordResponse>> listBySubject(@RequestParam ComplianceSubjectType subjectType,
			@RequestParam Long subjectId) {
		return ResponseEntity.ok(complianceService.listBySubject(subjectType, subjectId));
	}

	// e.g.
	// /api/compliance-records/recorded?from=2026-01-01T00:00:00Z&to=2026-01-31T23:59:59Z
	@GetMapping("/recorded")
	public ResponseEntity<List<ComplianceRecordResponse>> listRecordedBetween(@RequestParam @NotNull Instant from,
			@RequestParam @NotNull Instant to) {
		return ResponseEntity.ok(complianceService.listRecordedBetween(from, to));
	}

	// Convenience endpoint to pull all audits for this compliance record
	@GetMapping("/{id}/audits")
	public ResponseEntity<?> auditsForCompliance(@PathVariable Long id) {
		return ResponseEntity.ok(auditService.listByScope(ReportScope.COMPLIANCE, id));
	}

	// Minimal PATCH without an update DTO:
	// e.g. /api/compliance-records/5/result?result=PASS&updatedBy=sayan.maity
	@PatchMapping("/{id}/result")
	public ResponseEntity<ComplianceRecordResponse> updateResult(@PathVariable Long id,
			@RequestParam ComplianceResult result, @RequestParam String updatedBy) {
		return ResponseEntity.ok(complianceService.updateResult(id, result, updatedBy));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
		complianceService.delete(id);
		return ResponseEntity.ok(Map.of("message", "Compliance record deleted successfully", "id", id));
	}

}