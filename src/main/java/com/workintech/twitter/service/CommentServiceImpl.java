package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentsPatchRequestDto;
import com.workintech.twitter.dto.request.CommentsRequestDto;
import com.workintech.twitter.dto.response.CommentsResponseDto;
import com.workintech.twitter.entity.Comments;
import com.workintech.twitter.entity.Tweets;
import com.workintech.twitter.entity.Users;
import com.workintech.twitter.exceptions.CommentsNotFoundException;
import com.workintech.twitter.exceptions.TweetsNotFoundException;
import com.workintech.twitter.exceptions.UnauthorizedException;
import com.workintech.twitter.exceptions.UserNotFoundException;
import com.workintech.twitter.mapper.CommentsMapper;
import com.workintech.twitter.repository.CommentsRepository;
import com.workintech.twitter.repository.TweetsRepository;
import com.workintech.twitter.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentsService{

    @Autowired
    private final CommentsRepository commentsRepository;

    @Autowired
    private final UsersRepository usersRepository;

    @Autowired
    private final TweetsRepository tweetsRepository;

    @Autowired
    private CommentsMapper mapper;

    @Override
    public List<CommentsResponseDto> findAll() {
        return commentsRepository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @Override
    public CommentsResponseDto findById(Long id) {
        Optional<Comments> optionalComments = commentsRepository.findById(id);
        if (optionalComments.isPresent()){
            Comments comments =optionalComments.get();
            return mapper.toResponseDto(comments);
        }
        throw new CommentsNotFoundException("Comment Bulunamadı, id : " +id);
    }

    @Override
    public CommentsResponseDto create(CommentsRequestDto commentsRequestDto) {
        Users users = usersRepository.findById(commentsRequestDto.userId())
                .orElseThrow(() -> new UserNotFoundException("User bulunamadı, id : " + commentsRequestDto.userId()));

        Tweets tweet = tweetsRepository.findById(commentsRequestDto.tweetId())
                .orElseThrow(() -> new TweetsNotFoundException("Twit bulunamadı, id : " + commentsRequestDto.tweetId()));


        Comments comments = mapper.toEntity(commentsRequestDto);
        comments.setUsers(users);
        comments.setTweets(tweet);
        comments = commentsRepository.save(comments);
        return mapper.toResponseDto(comments);
    }

    @Override
    public CommentsResponseDto createOrReplace(Long id, CommentsRequestDto commentsRequestDto) {
        Optional<Comments> optionalComment = commentsRepository.findById(id);

        if (optionalComment.isPresent()) {

            Comments existingComment = optionalComment.get();
            existingComment.setContent(commentsRequestDto.content());
            Comments updated = commentsRepository.save(existingComment);
            return mapper.toResponseDto(updated);

        } else {

            Users users = usersRepository.findById(commentsRequestDto.userId())
                    .orElseThrow(() -> new UserNotFoundException("User bulunamadı, id : " + commentsRequestDto.userId()));
            Tweets tweet = tweetsRepository.findById(commentsRequestDto.tweetId())
                    .orElseThrow(() -> new TweetsNotFoundException("Twit bulunamadı, id : " + commentsRequestDto.tweetId()));
            Comments newComment = mapper.toEntity(commentsRequestDto);
            newComment.setId(id);
            newComment.setUsers(users);
            newComment.setTweets(tweet);

            Comments saved = commentsRepository.save(newComment);
            return mapper.toResponseDto(saved);
        }
    }

    @Override
    public CommentsResponseDto update(Long id, CommentsPatchRequestDto commentsPatchRequestDto) {
        Comments commentsToUpdate = commentsRepository
                .findById(id)
                .orElseThrow(()-> new CommentsNotFoundException("Comment bulunamadı, id : " + id));
        mapper.updateToEntity(commentsToUpdate,commentsPatchRequestDto);
        commentsRepository.save(commentsToUpdate);
        return mapper.toResponseDto(commentsToUpdate);
    }

    @Override
    public void delete(Long id, Long userId) {
        Comments comment = commentsRepository.findById(id)
                .orElseThrow(() -> new CommentsNotFoundException("Comment bulunamadı, id : " + id));
        
        Long commentOwnerId = comment.getUsers().getId();
        Long tweetOwnerId = comment.getTweets().getUsers().getId();
        
        if (!commentOwnerId.equals(userId) && !tweetOwnerId.equals(userId)) {
            throw new UnauthorizedException("Bu yorumu sadece yorum sahibi veya tweet sahibi silebilir");
        }
        
        commentsRepository.deleteById(id);
    }
}
