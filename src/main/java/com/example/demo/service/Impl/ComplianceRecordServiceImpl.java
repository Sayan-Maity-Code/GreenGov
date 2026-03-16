package com.example.demo.service.Impl;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.ComplianceRecordResponse;
import com.example.demo.dto.CreateComplianceRecordRequest;
import com.example.demo.models.ComplianceRecord;
import com.example.demo.models.Enums.ComplianceResult;
import com.example.demo.models.Enums.ComplianceSubjectType;
import com.example.demo.repositories.ComplianceRecordRepository;
import com.example.demo.service.ComplianceRecordService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ComplianceRecordServiceImpl implements ComplianceRecordService {

	private final ComplianceRecordRepository repository;

	@Override
	public ComplianceRecordResponse create(CreateComplianceRecordRequest r) {
		// Optional: uniqueness check for referenceCode if present
		if (r.getReferenceCode() != null && repository.existsByReferenceCode(r.getReferenceCode())) {
			throw new IllegalArgumentException("Reference code already exists: " + r.getReferenceCode());
		}

		ComplianceRecord c = new ComplianceRecord();
		// Manual mapping (no mapper)
		c.setSubjectType(r.getSubjectType());
		c.setSubjectId(r.getSubjectId());
		c.setEntityId(r.getEntityId());
		c.setResult(r.getResult());
		c.setRecordedDate(r.getRecordedDate());
		c.setReferenceCode(r.getReferenceCode());
		c.setNotes(r.getNotes());
		c.setEvidenceURL(r.getEvidenceURL());
		c.setComplianceManagerId(r.getComplianceManagerId());

		// CreatedUpdatedLogs fields
		c.setCreatedBy(r.getCreatedBy());
		c.setUpdatedBy(r.getCreatedBy());

		c = repository.save(c);
		return toDto(c);// this method is declared at end to convert the Entity object into DTO
	}

	@Override
	@Transactional(readOnly = true)
	public ComplianceRecordResponse getById(Long id) {
		ComplianceRecord c = repository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Compliance record not found: " + id));
		return toDto(c);
	}

	@Override
	@Transactional(readOnly = true)
	public List<ComplianceRecordResponse> listBySubject(ComplianceSubjectType subjectType, Long subjectId) {
		return repository.findBySubjectTypeAndSubjectIdOrderByRecordedDateDesc(subjectType, subjectId).stream()
				.map(x -> toDto(x)).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public List<ComplianceRecordResponse> listRecordedBetween(Instant from, Instant to) {
		return repository.findByRecordedDateBetweenOrderByRecordedDateDesc(from, to).stream().map(this::toDto).toList();
	}

	@Override
	public ComplianceRecordResponse updateResult(Long id, ComplianceResult result, String updatedBy) {
		ComplianceRecord c = repository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Compliance record not found: " + id));
		c.setResult(result);
		c.setUpdatedBy(updatedBy);
		return toDto(c);
	}

	@Override
	public void delete(Long id) {
		if (!repository.existsById(id)) {
			throw new EntityNotFoundException("Compliance record not found: " + id);
		}
		repository.deleteById(id);
	}

	// ------- Mapping helpers (local & simple) -------

	private ComplianceRecordResponse toDto(ComplianceRecord c) {
		ComplianceRecordResponse dto = new ComplianceRecordResponse();
		dto.setId(c.getId());
		dto.setSubjectType(c.getSubjectType());
		dto.setSubjectId(c.getSubjectId());
		dto.setEntityId(c.getEntityId());
		dto.setResult(c.getResult());
		dto.setRecordedDate(c.getRecordedDate());
		dto.setReferenceCode(c.getReferenceCode());
		dto.setNotes(c.getNotes());
		dto.setEvidenceURL(c.getEvidenceURL());
		dto.setComplianceManagerId(c.getComplianceManagerId());
		dto.setCreatedAt(c.getCreatedAt());
		dto.setUpdatedAt(c.getUpdatedAt());
		dto.setCreatedBy(c.getCreatedBy());
		dto.setUpdatedBy(c.getUpdatedBy());
		return dto;
	}
}