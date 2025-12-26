package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetsPatchRequesDto;
import com.workintech.twitter.dto.request.TweetsRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.entity.Tweets;
import com.workintech.twitter.entity.Users;
import com.workintech.twitter.exceptions.TweetsNotFoundException;
import com.workintech.twitter.exceptions.UnauthorizedException;
import com.workintech.twitter.exceptions.UserNotFoundException;
import com.workintech.twitter.mapper.TweetsMapper;
import com.workintech.twitter.repository.TweetsRepository;
import com.workintech.twitter.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TweetsServiceImpl implements TweetsService{

    @Autowired
    private final TweetsRepository tweetsRepository;

    @Autowired
    private final UsersRepository usersRepository;

    @Autowired
    private final TweetsMapper mapper;

    @Override
    public List<TweetsResponseDto> findAll() {
        return tweetsRepository
                .findAll()
                .stream().map(mapper::toResponseDto)
                .toList();
    }

    @Override
    public TweetsResponseDto findById(Long id) {
        Optional<Tweets> optionalTweets = tweetsRepository.findById(id);
        if (optionalTweets.isPresent()){
            Tweets tweet = optionalTweets.get();
            return mapper.toResponseDto(tweet);
        }

        throw new TweetsNotFoundException("Tweet bulunamadı, id : " +id);

    }

    @Override
    public List<TweetsResponseDto> findByUserId(Long userId) {
        List<Tweets> tweets = tweetsRepository.findByUserId(userId);
        return tweets.stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @Override
    public TweetsResponseDto create(TweetsRequestDto tweetsRequestDto) {

        Users users = usersRepository.findById(tweetsRequestDto.userId())
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı: " + tweetsRequestDto.userId()));

        Tweets tweets = mapper.toEntity(tweetsRequestDto);
        tweets.setUsers(users);
        tweets=tweetsRepository.save(tweets);
        return mapper.toResponseDto(tweets);

    }

    @Override
    public TweetsResponseDto createOrReplace(Long id, TweetsRequestDto tweetsRequestDto) {
        return tweetsRepository.findById(id).map(existingTweet -> {
            existingTweet.setContent(tweetsRequestDto.content());
            Tweets updatedTweet = tweetsRepository.save(existingTweet);
            return mapper.toResponseDto(updatedTweet);

        }).orElseGet(() -> {
            Users users = usersRepository.findById(tweetsRequestDto.userId())
                    .orElseThrow(() -> new UserNotFoundException("User bulunamadı, id : " + id));

            Tweets newTweet = mapper.toEntity(tweetsRequestDto);
            newTweet.setId(id);
            newTweet.setUsers(users);

            return mapper.toResponseDto(tweetsRepository.save(newTweet));
        });
    }

    @Override
    public TweetsResponseDto update(Long id, TweetsPatchRequesDto tweetsPatchRequesDto) {

        Tweets tweetsToUpdate = tweetsRepository
                .findById(id)
                .orElseThrow(()-> new TweetsNotFoundException("Tweet bulunamadı, id : " + id));

        mapper.updateEntity(tweetsToUpdate,tweetsPatchRequesDto);
        tweetsRepository.save(tweetsToUpdate);
        return mapper.toResponseDto(tweetsToUpdate);
    }

    @Override
    public void delete(Long id, Long userId) {
        Tweets tweet = tweetsRepository.findById(id)
                .orElseThrow(() -> new TweetsNotFoundException("Tweet bulunamadı, id : " + id));
        
        if (!tweet.getUsers().getId().equals(userId)) {
            throw new UnauthorizedException("Bu tweet'i sadece tweet sahibi silebilir");
        }
        
        tweetsRepository.deleteById(id);
    }

    @Override
    public TweetsResponseDto likeTweet(Long tweetId, Long userId) {

        Tweets tweet = tweetsRepository.findById(tweetId)
                .orElseThrow(() -> new TweetsNotFoundException("Tweet bulunamadı, id :" + tweetId));
        Users users = usersRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User bulunamadı, id : " + userId));

        boolean alreadyLiked = users.getLikedTweet().stream()
                .anyMatch(t -> t.getId().equals(tweetId));

        if (alreadyLiked) {
            tweet = tweetsRepository.findById(tweetId).orElseThrow();
            return mapper.toResponseDto(tweet);
        }

        users.getLikedTweet().add(tweet);
        usersRepository.save(users);

        tweet = tweetsRepository.findById(tweetId).orElseThrow();
        return mapper.toResponseDto(tweet);
    }

    @Override
    public TweetsResponseDto retweet(Long tweetId, Long userId) {

        Tweets tweet = tweetsRepository.findById(tweetId)
                .orElseThrow(() -> new TweetsNotFoundException("Tweet bulunamadı, id : " + tweetId));
        Users users = usersRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User bulunamadı, id : " + userId));

        users.getRetweetedTweets().add(tweet);
        usersRepository.save(users);

        return mapper.toResponseDto(tweet);
    }

    @Override
    public TweetsResponseDto unlikeTweet(Long tweetId, Long userId) {
        Optional<Tweets> optionalTweets = tweetsRepository.findById(tweetId);
        Optional<Users> optionalUsers = usersRepository.findById(userId);
        if (optionalTweets.isPresent() && optionalUsers.isPresent()){
            Tweets tweets = optionalTweets.get();
            Users users = optionalUsers.get();
            if (users.getLikedTweet().remove(tweets)){
                usersRepository.save(users);
            }
            return mapper.toResponseDto(tweets);
        }
        else{
            if (optionalUsers.isEmpty()){
                throw new UserNotFoundException("User bulunamadı, id : " + userId);
            }
            throw new TweetsNotFoundException("Twit bulunamadı, id : " +tweetId);
        }
    }

    @Override
    public void deleteRetweet(Long tweetId, Long userId) {
        Optional<Tweets> optionalTweet = tweetsRepository.findById(tweetId);
        Optional<Users> optionalUsers = usersRepository.findById(userId);

        if (optionalTweet.isPresent() && optionalUsers.isPresent()) {
            Tweets tweet = optionalTweet.get();
            Users users = optionalUsers.get();

            if (users.getRetweetedTweets().contains(tweet)) {
                users.getRetweetedTweets().remove(tweet);
                usersRepository.save(users);
            }
        } else {
            if (optionalUsers.isEmpty()) {
                throw new UserNotFoundException("User bulunamadı, id : " + userId);
            }
            throw new TweetsNotFoundException("Twit bulunamadı, id : " + tweetId);
        }
    }
}
