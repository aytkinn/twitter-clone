package com.workintech.twitter.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record TweetsPatchRequesDto(String content,@JsonProperty("created_at")Instant createdAt,
                                   @JsonProperty("updated_at") Instant updatedAt) {}
