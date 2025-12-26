package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.LikeRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.service.TweetsService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dislike")
@RequiredArgsConstructor
public class DislikeController {
    private final TweetsService tweetsService;

    @PostMapping
    public TweetsResponseDto dislike(@Validated @RequestBody LikeRequestDto likeRequestDto) {
        return tweetsService.unlikeTweet(likeRequestDto.tweetId(), likeRequestDto.userId());
    }
}

