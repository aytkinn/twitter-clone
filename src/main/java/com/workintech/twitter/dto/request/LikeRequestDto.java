package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LikeRequestDto(
        @NotNull
        @Positive
        Long tweetId,
        @NotNull
        @Positive
        Long userId
) {
}

