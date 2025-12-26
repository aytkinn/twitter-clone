package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.RetweetRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.service.TweetsService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/retweet")
@RequiredArgsConstructor
public class RetweetController {
    private final TweetsService tweetsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TweetsResponseDto retweet(@Validated @RequestBody RetweetRequestDto retweetRequestDto) {
        return tweetsService.retweet(retweetRequestDto.tweetId(), retweetRequestDto.userId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRetweet(@Positive @PathVariable("id") Long tweetId,
                              @RequestParam("userId") @Positive Long userId) {
        tweetsService.deleteRetweet(tweetId, userId);
    }
}

