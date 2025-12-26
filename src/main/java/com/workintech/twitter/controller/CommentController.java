package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.CommentsRequestDto;
import com.workintech.twitter.dto.response.CommentsResponseDto;
import com.workintech.twitter.service.CommentsService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentsService commentsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentsResponseDto create(@Validated @RequestBody CommentsRequestDto commentsRequestDto){
        return commentsService.create(commentsRequestDto);
    }

    @PutMapping("/{id}")
    public CommentsResponseDto update(@Positive @PathVariable("id") Long id,
                                      @Validated @RequestBody CommentsRequestDto commentsRequestDto){
        return commentsService.createOrReplace(id, commentsRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Positive @PathVariable("id") Long id,
                       @RequestParam("userId") @Positive Long userId){
        commentsService.delete(id, userId);
    }
}

