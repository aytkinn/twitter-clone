package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetsPatchRequesDto;
import com.workintech.twitter.dto.request.TweetsRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;

import java.util.List;

public interface TweetsService {
    List<TweetsResponseDto> findAll();
    TweetsResponseDto findById(Long id);
    List<TweetsResponseDto> findByUserId(Long userId);
    TweetsResponseDto create(TweetsRequestDto tweetsRequestDto);
    TweetsResponseDto createOrReplace(Long id, TweetsRequestDto tweetsRequestDto);
    TweetsResponseDto update(Long id, TweetsPatchRequesDto tweetsPatchRequesDto);
    void delete(Long id, Long userId);

    TweetsResponseDto likeTweet(Long tweetId,Long userId);
    TweetsResponseDto retweet(Long tweetId, Long userId);
    TweetsResponseDto unlikeTweet(Long tweetId, Long userId);
    void deleteRetweet (Long tweetId, Long userId);

}
