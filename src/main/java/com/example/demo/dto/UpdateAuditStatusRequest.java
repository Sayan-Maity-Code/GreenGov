package com.example.demo.dto;

import com.example.demo.models.Enums.AuditStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateAuditStatusRequest {
	@NotNull
	private AuditStatus status;
	@NotBlank
	private String updatedBy;
}