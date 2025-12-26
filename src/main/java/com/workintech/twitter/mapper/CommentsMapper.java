package com.workintech.twitter.mapper;

import com.workintech.twitter.dto.request.CommentsPatchRequestDto;
import com.workintech.twitter.dto.request.CommentsRequestDto;
import com.workintech.twitter.dto.response.CommentsResponseDto;
import com.workintech.twitter.entity.Comments;
import org.springframework.stereotype.Component;

@Component
public class CommentsMapper {
    public Comments toEntity(CommentsRequestDto commentsRequestDto){
        Comments comments = new Comments();
        comments.setContent(commentsRequestDto.content());
        return comments;
    }

    public CommentsResponseDto toResponseDto(Comments comments){
        return new CommentsResponseDto(
                comments.getId(),
                comments.getUsers().getId(),
                comments.getUsers().getUserName(),
                comments.getContent(),
                comments.getCreatedAt(),
                comments.getUpdatedAt()
        );
    }

    public void updateToEntity(Comments updateComments, CommentsPatchRequestDto commentsPatchRequestDto){

        if (commentsPatchRequestDto.content() != null)
            updateComments.setContent(commentsPatchRequestDto.content());
        if (commentsPatchRequestDto.createdAt() != null)
            updateComments.setCreatedAt(commentsPatchRequestDto.createdAt());
        if (commentsPatchRequestDto.updatedAt() != null)
            updateComments.setUpdatedAt(commentsPatchRequestDto.updatedAt());
    }
}
