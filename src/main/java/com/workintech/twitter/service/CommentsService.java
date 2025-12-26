package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentsPatchRequestDto;
import com.workintech.twitter.dto.request.CommentsRequestDto;
import com.workintech.twitter.dto.response.CommentsResponseDto;

import java.util.List;

public interface CommentsService {
    List<CommentsResponseDto> findAll();
    CommentsResponseDto findById(Long id);
    CommentsResponseDto create(CommentsRequestDto commentsRequestDto);
    CommentsResponseDto createOrReplace(Long id, CommentsRequestDto commentsRequestDto);
    CommentsResponseDto update(Long id, CommentsPatchRequestDto commentsPatchRequestDto);
    void delete(Long id, Long userId);

}
