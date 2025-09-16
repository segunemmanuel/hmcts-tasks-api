package uk.gov.hmcts.tasks.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import uk.gov.hmcts.tasks.domain.TaskStatus;

import java.time.OffsetDateTime;

public record TaskCreateRequest(
        @NotBlank @Size(max = 200) String title,
        @Size(max = 1000) String description,
        TaskStatus status,
        OffsetDateTime dueAt
) {}
