package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.TweetsRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.service.TweetsService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tweet")
@RequiredArgsConstructor
public class TweetController {
    private final TweetsService tweetsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TweetsResponseDto create(@Validated @RequestBody TweetsRequestDto tweetsRequestDto){
        return tweetsService.create(tweetsRequestDto);
    }

    @GetMapping("/findByUserId")
    public List<TweetsResponseDto> findByUserId(@RequestParam("userId") @Positive Long userId){
        return tweetsService.findByUserId(userId);
    }

    @GetMapping("/findById")
    public TweetsResponseDto findById(@RequestParam("id") @Positive Long id){
        return tweetsService.findById(id);
    }

    @PutMapping("/{id}")
    public TweetsResponseDto update(@Positive @PathVariable("id") Long id,
                                    @Validated @RequestBody TweetsRequestDto tweetsRequestDto){
        return tweetsService.createOrReplace(id, tweetsRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Positive @PathVariable("id") Long id,
                       @RequestParam("userId") @Positive Long userId){
        tweetsService.delete(id, userId);
    }
}

