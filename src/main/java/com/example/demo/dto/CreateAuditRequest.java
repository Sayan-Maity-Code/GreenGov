package com.example.demo.dto;

import java.time.Instant;

import com.example.demo.models.Enums.AuditStatus;
import com.example.demo.models.Enums.ReportScope;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAuditRequest {
	@NotNull
	private Long officerId;
	@NotNull
	private ReportScope scope;
	@NotNull
	private Long scopeId;

	@Size(max = 250)
	private String summary;
	private String findings;

	@NotNull
	private Instant openedDate;
	private Instant closedDate;

	@NotNull
	private AuditStatus status; // default could be set in service if you like
	@Min(1)
	@Max(5)
	private Integer severity;
	@Size(max = 200)
	private String externalRef;

	// Required by CreatedUpdatedLogs
	@NotBlank
	private String createdBy;
}