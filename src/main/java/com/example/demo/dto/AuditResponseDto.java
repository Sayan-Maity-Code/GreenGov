package com.example.demo.dto;

import java.time.Instant;

import com.example.demo.models.Enums.AuditStatus;
import com.example.demo.models.Enums.ReportScope;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditResponseDto {
	private Long id;
	private Long officerId;
	private ReportScope scope;
	private Long scopeId;
	private String summary;
	private String findings;
	private Instant openedDate;
	private Instant closedDate;
	private AuditStatus status;
	private Integer severity;
	private String externalRef;

	// audit meta
	private Instant createdAt;
	private Instant updatedAt;
	private String createdBy;
	private String updatedBy;
}