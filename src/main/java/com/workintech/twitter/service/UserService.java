package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.UsersPatchRequestDto;
import com.workintech.twitter.dto.request.UsersRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.dto.response.UsersResponseDto;

import java.util.List;

public interface UserService {

  List<UsersResponseDto> findAll();
  UsersResponseDto findById(Long id);
  UsersResponseDto create(UsersRequestDto usersRequestDto);
  UsersResponseDto createOrReplace(Long id, UsersRequestDto usersRequestDto);
  UsersResponseDto update(Long id, UsersPatchRequestDto usersPatchRequestDto);
  void delete(Long id);

  List<UsersResponseDto> searchByName(String userName);
  List<TweetsResponseDto> getTweets(Long id);
  UsersResponseDto findByEmail(String email);

}
