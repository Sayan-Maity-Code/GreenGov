package com.example.demo.dto;

import java.time.Instant;

import com.example.demo.models.Enums.ComplianceResult;
import com.example.demo.models.Enums.ComplianceSubjectType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateComplianceRecordRequest {

	@NotNull
	private ComplianceSubjectType subjectType;

	@NotNull
	private Long subjectId;

	@NotNull
	private Long entityId;

	@NotNull
	private ComplianceResult result;

	@NotNull
	private Instant recordedDate;

	@Size(max = 200, message = "Reference Code can not be greater than 200 in size")
	private String referenceCode;

	private String notes;

	@Size(max = 300, message = "Size of the URL can not be greater than 300 in size")
	private String evidenceURL;

	@NotNull
	private Long complianceManagerId;

	// Needed for CreatedUpdatedLogs
	@NotBlank
	private String createdBy;
}