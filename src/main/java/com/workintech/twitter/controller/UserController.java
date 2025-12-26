package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.UsersPatchRequestDto;
import com.workintech.twitter.dto.request.UsersRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.dto.response.UsersResponseDto;
import com.workintech.twitter.service.UserService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UsersResponseDto> findAll(){
        return userService.findAll();
    }

    @GetMapping("/search")
    public List<UsersResponseDto> search(@RequestParam(value = "userName", required = true) String name){

        return userService.searchByName(name);
    }

    @GetMapping("/{id}")
    public UsersResponseDto findById(@Positive @PathVariable("id") Long id){

        return userService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsersResponseDto create(@Validated @RequestBody UsersRequestDto usersRequestDto){

        return userService.create(usersRequestDto);
    }

    @PutMapping("/{id}")
    public UsersResponseDto createOrReplace(@Positive @PathVariable ("id") Long id, @Validated  @RequestBody UsersRequestDto usersRequestDto){
        return userService.createOrReplace(id, usersRequestDto);
    }

    @PatchMapping("/{id}")

    public UsersResponseDto update(@Positive @PathVariable ("id") Long id, @Validated @RequestBody UsersPatchRequestDto usersPatchRequestDto){
        return userService.update(id, usersPatchRequestDto);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)

    public void delete (@Positive @PathVariable("id") Long id){
        userService.delete(id);
    }



    @GetMapping("{id}/tweets")
    public List<TweetsResponseDto> getTweets(@Positive @PathVariable ("id") Long id){
        return userService.getTweets(id);
    }

    @GetMapping("/by-email")
    public UsersResponseDto findByEmail(@RequestParam("email") String email){
        return userService.findByEmail(email);
    }

}
