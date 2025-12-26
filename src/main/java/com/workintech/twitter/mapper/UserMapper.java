package com.workintech.twitter.mapper;

import com.workintech.twitter.dto.request.UsersPatchRequestDto;
import com.workintech.twitter.dto.request.UsersRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.dto.response.UsersResponseDto;
import com.workintech.twitter.entity.Users;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    private final TweetsMapper tweetsMapper;

    public UserMapper(TweetsMapper tweetsMapper) {
        this.tweetsMapper = tweetsMapper;
    }

    public Users toEntity(UsersRequestDto usersRequestDto){
        Users users = new Users();
        users.setUserName(usersRequestDto.userName());
        users.setEmail(usersRequestDto.email());
        users.setPassword(usersRequestDto.password());
        return users;
    }

    public UsersResponseDto toResponseDto (Users user){
        List<TweetsResponseDto> tweetsResponseDtos = user.getTweets().stream()
                .map(tweetsMapper::toResponseDto)
                .toList();
        return new UsersResponseDto(user.getId(), user.getUserName(), user.getEmail(),
                user.getPassword(),user.getCreatedAt(),tweetsResponseDtos);
    }

    public void updateEntity(Users usersToUpdate, UsersPatchRequestDto usersPatchRequestDto){
        if (usersPatchRequestDto.userName() != null)
            usersToUpdate.setUserName(usersPatchRequestDto.userName());


        if (usersPatchRequestDto.email() != null)
            usersToUpdate.setEmail(usersPatchRequestDto.email());


        if (usersPatchRequestDto.password() != null)
            usersToUpdate.setPassword(usersPatchRequestDto.password());


    }
}
