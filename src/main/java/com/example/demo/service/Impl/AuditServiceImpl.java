package com.example.demo.service.Impl;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.AuditResponseDto;
import com.example.demo.dto.CreateAuditRequest;
import com.example.demo.models.Audit;
import com.example.demo.models.Enums.AuditStatus;
import com.example.demo.models.Enums.ReportScope;
import com.example.demo.repositories.AuditRepository;
import com.example.demo.service.AuditService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@Transactional // If an unchecked exception (like RuntimeException) is thrown, the transaction
				// rolls back (atomic) and commits at the end of the b operation.
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {
	// tells Spring to inject a concrete implementation of AuditRepository (Spring
	// generates it at runtime)
	private final AuditRepository auditRepository;

	@Override
	// Create: Accepts a request DTO → maps to entity → saves it → returns a
	// response DTO.
	public AuditResponseDto create(CreateAuditRequest request) {
		Audit a = new Audit();
		a.setOfficerId(request.getOfficerId());
		a.setScope(request.getScope());
		a.setScopeId(request.getScopeId());
		a.setSummary(request.getSummary());
		a.setFindings(request.getFindings());
		a.setOpenedDate(request.getOpenedDate());
		a.setClosedDate(request.getClosedDate());
		a.setStatus(request.getStatus());
		a.setSeverity(request.getSeverity());
		a.setExternalRef(request.getExternalRef());

		// CreatedUpdatedLogs fields
		a.setCreatedBy(request.getCreatedBy());
		a.setUpdatedBy(request.getCreatedBy());

		a = auditRepository.save(a);
		return toDto(a);
	}

	@Override
	@Transactional(readOnly = true) // This method only reads from DB — optimize it and don’t allow accidental
									// updates.
	// Get: Loads from DB by ID → returns a response DTO.
	public AuditResponseDto getById(Long id) {
		Audit a = auditRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Audit not found: " + id));
		return toDto(a);
	}

	@Override
	@Transactional(readOnly = true)
	// List: Runs a select query → maps each entity to response DTO as per scope.
	public List<AuditResponseDto> listByScope(ReportScope scope, Long scopeId) {
		return auditRepository.findByScopeAndScopeIdOrderByOpenedDateDesc(scope, scopeId).stream().map(this::toDto)
				.toList();
	}

	@Override
	@Transactional(readOnly = true)
	// List: Runs a select query → maps each entity to response DTO as per dated
	// condition.
	public List<AuditResponseDto> listOpenedBetween(Instant from, Instant to) {
		return auditRepository.findByOpenedDateBetweenOrderByOpenedDateDesc(from, to).stream().map(this::toDto)
				.toList();
	}

	@Override
	// Update status: Loads entity → changes fields → transaction commits → DB row
	// updates.
	public AuditResponseDto updateStatus(Long id, AuditStatus status, String updatedBy) {
		Audit a = auditRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Audit not found: " + id));
		a.setStatus(status);
		a.setUpdatedBy(updatedBy);
		// updatedAt handled by @PreUpdate in CreatedUpdatedLogs
		return toDto(a);
	}

	@Override
	// Delete: Checks existence → deletes by ID.
	public void delete(Long id) {
		if (!auditRepository.existsById(id)) {
			throw new EntityNotFoundException("Audit not found: " + id);
		}
		auditRepository.deleteById(id);
	}

	// It converts your database entity (Audit) into a response object
	// (AuditResponseDto) that is safe and clean to send back to the client
	private AuditResponseDto toDto(Audit a) {
		AuditResponseDto dto = new AuditResponseDto();
		dto.setId(a.getId());
		dto.setOfficerId(a.getOfficerId());
		dto.setScope(a.getScope());
		dto.setScopeId(a.getScopeId());
		dto.setSummary(a.getSummary());
		dto.setFindings(a.getFindings());
		dto.setOpenedDate(a.getOpenedDate());
		dto.setClosedDate(a.getClosedDate());
		dto.setStatus(a.getStatus());
		dto.setSeverity(a.getSeverity());
		dto.setExternalRef(a.getExternalRef());
		dto.setCreatedAt(a.getCreatedAt());
		dto.setUpdatedAt(a.getUpdatedAt());
		dto.setCreatedBy(a.getCreatedBy());
		dto.setUpdatedBy(a.getUpdatedBy());
		return dto;
	}
}