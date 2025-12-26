package com.workintech.twitter.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

import java.time.Instant;

public record UsersPatchRequestDto(@JsonProperty("user_name") @Size(max = 30)String userName, @Size(max = 100)String email,
                                   @Size(max = 30)String password, @JsonProperty("created_at")Instant createdAt){}
