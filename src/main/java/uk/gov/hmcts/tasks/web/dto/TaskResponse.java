package uk.gov.hmcts.tasks.web.dto;

import uk.gov.hmcts.tasks.domain.TaskStatus;
import java.time.Instant;
import java.time.OffsetDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        OffsetDateTime dueAt,
        Instant createdAt
) {}
