package com.grid07.backend_guardrail_system.dto.request;

import com.grid07.backend_guardrail_system.entity.AuthorType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CommentRequest(

        @NotNull(message = "Author ID is required")
        Long authorId,

        @NotNull(message = "Author type is required")
        AuthorType authorType,

        @NotBlank(message = "Content is required")
        @Size(max = 5000, message = "Content too long")
        String content,

        // null represents top-level comment
        Long parentCommentId

) {
}