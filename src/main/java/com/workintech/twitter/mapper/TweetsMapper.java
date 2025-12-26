package com.workintech.twitter.mapper;

import com.workintech.twitter.dto.request.TweetsPatchRequesDto;
import com.workintech.twitter.dto.request.TweetsRequestDto;
import com.workintech.twitter.dto.response.CommentsResponseDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.entity.Tweets;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TweetsMapper {

    private final CommentsMapper commentsMapper;

    public TweetsMapper(CommentsMapper commentsMapper) {
        this.commentsMapper = commentsMapper;
    }

    public Tweets toEntity(TweetsRequestDto tweetsRequestDto){
        Tweets tweets = new Tweets();
        tweets.setContent(tweetsRequestDto.content());
        return tweets;
    }

    public TweetsResponseDto toResponseDto(Tweets tweets){
        List<Long> likedByUserIds = tweets.getLikedByUser().stream()
                .map(user -> user.getId())
                .collect(Collectors.toList());
        
        List<String> likedByUserNames = tweets.getLikedByUser().stream()
                .map(user -> user.getUserName())
                .collect(Collectors.toList());
        
        List<CommentsResponseDto> comments = tweets.getComments().stream()
                .map(commentsMapper::toResponseDto)
                .collect(Collectors.toList());
        
        return new TweetsResponseDto(
                tweets.getId(),
                tweets.getUsers().getId(),
                tweets.getContent(),
                tweets.getCreatedAt(),
                tweets.getUpdatedAt(),
                likedByUserIds,
                likedByUserNames,
                comments
        );
    }

    public void updateEntity(Tweets updateTweets, TweetsPatchRequesDto tweetsPatchRequesDto){

        if (tweetsPatchRequesDto.content() != null)
            updateTweets.setContent(tweetsPatchRequesDto.content());
        if (tweetsPatchRequesDto.createdAt() != null)
            updateTweets.setCreatedAt(tweetsPatchRequesDto.createdAt());
        if (tweetsPatchRequesDto.updatedAt() != null)
            updateTweets.setUpdatedAt(tweetsPatchRequesDto.updatedAt());
    }
}
