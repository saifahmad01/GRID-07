package com.grid07.backend_guardrail_system.dto.response;

import com.grid07.backend_guardrail_system.entity.AuthorType;

import java.time.LocalDateTime;

public record CommentResponse(

        Long id,
        Long postId,
        Long authorId,
        AuthorType authorType,
        String content,
        int depthLevel,
        LocalDateTime createdAt

) {
}