package com.workintech.twitter.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

import java.time.Instant;

public record UsersRequestDto(

    @NotNull
    @NotEmpty
    @NotBlank
    @Size(max = 30)
    @JsonProperty("user_name")
    String userName,

    @NotNull
    @NotBlank
    @NotEmpty
    @Email
    @Size(max = 100)
    String email,

    @NotNull
    @NotEmpty
    @NotBlank
    @Size(max = 30)
    String password,

    @NotNull
    @NotBlank
    @NotEmpty
    @JsonProperty("created_at")
    Instant createdAt

) {
}
