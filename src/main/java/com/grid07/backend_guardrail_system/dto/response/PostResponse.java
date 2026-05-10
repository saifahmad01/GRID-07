package com.grid07.backend_guardrail_system.dto.response;

import com.grid07.backend_guardrail_system.entity.AuthorType;

import java.time.LocalDateTime;

public record PostResponse(

        Long id,
        String content,
        Long authorId,
        AuthorType authorType,
        LocalDateTime createdAt

) {
}