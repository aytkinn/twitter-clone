package com.workintech.twitter.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.List;

public record TweetsResponseDto(
        Long id,
        Long userId,
        String content,
        @JsonProperty("created_at") Instant createdAt,
        @JsonProperty("updated_at") Instant updatedAt,
        List<Long> likedByUserIds,
        List<String> likedByUserNames,
        List<CommentsResponseDto> comments
) {
}
