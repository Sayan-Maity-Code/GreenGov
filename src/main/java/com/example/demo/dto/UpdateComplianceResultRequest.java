package com.example.demo.dto;

import com.example.demo.models.Enums.ComplianceResult;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateComplianceResultRequest {

	@NotNull
	private ComplianceResult result;

	@NotBlank
	private String updatedBy;
}