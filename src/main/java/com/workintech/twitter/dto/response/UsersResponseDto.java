package com.workintech.twitter.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.List;

public record UsersResponseDto(Long id, @JsonProperty("user_name")String userName, @Size(max = 100) String email, String password,
                               @JsonProperty("created_at")Instant createdAt, List<TweetsResponseDto> tweets)
{
}
