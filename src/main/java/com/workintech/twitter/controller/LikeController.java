package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.LikeRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.service.TweetsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/like")
@RequiredArgsConstructor
public class LikeController {
    private final TweetsService tweetsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TweetsResponseDto like(@Validated @RequestBody LikeRequestDto likeRequestDto) {
        return tweetsService.likeTweet(likeRequestDto.tweetId(), likeRequestDto.userId());
    }
}

