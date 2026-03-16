package com.example.demo.dto;

import java.time.Instant;

import com.example.demo.models.Enums.ComplianceResult;
import com.example.demo.models.Enums.ComplianceSubjectType;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ComplianceRecordResponse {
	private Long id;

	private ComplianceSubjectType subjectType; // PROJECT / PROGRAM / INCETIVE
	private Long subjectId;

	// No CitizenBusiness module yet, so keep as primitive ID
	private Long entityId;

	private ComplianceResult result;
	private Instant recordedDate;

	private String referenceCode;
	private String notes;
	private String evidenceURL;

	// No User module yet, so keep as primitive ID
	private Long complianceManagerId;

	// From CreatedUpdatedLogs
	private Instant createdAt;
	private Instant updatedAt;
	private String createdBy;
	private String updatedBy;
}