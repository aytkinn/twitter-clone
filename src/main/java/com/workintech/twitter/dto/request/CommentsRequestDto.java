package com.workintech.twitter.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CommentsRequestDto (
        @NotBlank
        @NotEmpty
        @NotNull
        @Size(max = 280)
        String content,

        @NotNull
        Long userId,

        @NotNull
        Long tweetId,

        @JsonProperty("created_at")
        Instant createdAt,

        @JsonProperty("updated_at")
        Instant updatedAt
){
}
