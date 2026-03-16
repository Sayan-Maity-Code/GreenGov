package com.example.demo.controllers;

import java.time.Instant;
import java.util.List;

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

import com.example.demo.dto.AuditResponseDto;
import com.example.demo.dto.CreateAuditRequest;
import com.example.demo.models.Enums.AuditStatus;
import com.example.demo.models.Enums.ReportScope;
import com.example.demo.service.AuditService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/audits")
@RequiredArgsConstructor
@Validated
public class AuditController {

	private final AuditService auditService;

	@PostMapping
	public ResponseEntity<AuditResponseDto> create(@Valid @RequestBody CreateAuditRequest request) {
		return ResponseEntity.ok(auditService.create(request));
	}

	@GetMapping("/{id}")
	public ResponseEntity<AuditResponseDto> getById(@PathVariable Long id) {
		return ResponseEntity.ok(auditService.getById(id));
	}

	// e.g. /api/audits/search?scope=COMPLIANCE&scopeId=123
	@GetMapping("/search")
	public ResponseEntity<List<AuditResponseDto>> listByScope(@RequestParam ReportScope scope,
			@RequestParam Long scopeId) {
		return ResponseEntity.ok(auditService.listByScope(scope, scopeId));
	}

	// e.g. /api/audits/opened?from=2026-01-01T00:00:00Z&to=2026-01-31T23:59:59Z
	@GetMapping("/opened")
	public ResponseEntity<List<AuditResponseDto>> listOpenedBetween(@RequestParam @NotNull Instant from,
			@RequestParam @NotNull Instant to) {
		return ResponseEntity.ok(auditService.listOpenedBetween(from, to));
	}

	// Minimal PATCH without an update DTO:
	// e.g. /api/audits/10/status?status=IN_PROGRESS&updatedBy=sayan.maity
	@PatchMapping("/{id}/status")
	public ResponseEntity<AuditResponseDto> updateStatus(@PathVariable Long id, @RequestParam AuditStatus status,
			@RequestParam String updatedBy) {
		return ResponseEntity.ok(auditService.updateStatus(id, status, updatedBy));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		auditService.delete(id);
		return ResponseEntity.noContent().build();
	}
}