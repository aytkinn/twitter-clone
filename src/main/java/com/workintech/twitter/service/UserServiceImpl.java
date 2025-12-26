package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.UsersPatchRequestDto;
import com.workintech.twitter.dto.request.UsersRequestDto;
import com.workintech.twitter.dto.response.TweetsResponseDto;
import com.workintech.twitter.dto.response.UsersResponseDto;
import com.workintech.twitter.entity.Users;
import com.workintech.twitter.exceptions.TweetsNotFoundException;
import com.workintech.twitter.exceptions.UserNotFoundException;
import com.workintech.twitter.mapper.TweetsMapper;
import com.workintech.twitter.mapper.UserMapper;
import com.workintech.twitter.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{


    @Autowired
    private final UsersRepository usersRepository;

    @Autowired
    private UserMapper mapper;

    @Autowired
    private final TweetsMapper tweetsMapper;


    @Override
    public List<UsersResponseDto> findAll() {
       return usersRepository.findAll()
               .stream()
               .map(mapper::toResponseDto)
               .toList();
    }


    @Override
    public UsersResponseDto findById(Long id) {
        Optional<Users> optionalUserResponseDto = usersRepository.findById(id);
        if (optionalUserResponseDto.isPresent()) {
            Users users = optionalUserResponseDto.get();
            return mapper.toResponseDto(users);
        }

        throw new UserNotFoundException("User bulunamadı, id : " + id);
    }


    @Override
    public UsersResponseDto create(UsersRequestDto usersRequestDto) {

        Users users = mapper.toEntity(usersRequestDto);

        users = usersRepository.save(users);

        return mapper.toResponseDto(users);
    }

    @Override
    public UsersResponseDto createOrReplace(Long id, UsersRequestDto usersRequestDto) {

        Users users = mapper.toEntity(usersRequestDto);
        Optional<Users> optionalUser = usersRepository.findById(id);
        if (optionalUser.isPresent()){
            users.setId(id);
            usersRepository.save(users);
            return mapper.toResponseDto(users);
        }
        usersRepository.save(users);

        return mapper.toResponseDto(users);
    }

    @Override
    public UsersResponseDto update(Long id, UsersPatchRequestDto usersPatchRequestDto) {

        Users usersToUpdate= usersRepository
                .findById(id)
                .orElseThrow(()-> new UserNotFoundException("User bulunamadı, id : " +id));

        mapper.updateEntity(usersToUpdate, usersPatchRequestDto);

        usersRepository.save(usersToUpdate);

        return mapper.toResponseDto(usersToUpdate);

    }


    @Override
    public void delete(Long id) {
    usersRepository.deleteById(id);
    }

    @Override
    public List<UsersResponseDto> searchByName(String name) {
        return usersRepository
                .searchByName(name)
                .stream().map(mapper::toResponseDto)
                .toList();
    }

    @Override
    public List<TweetsResponseDto> getTweets(Long id) {

        Optional<Users> optionalUser = usersRepository.findById(id);
        if (optionalUser.isPresent()){
            return optionalUser
                    .get()
                    .getTweets()
                    .stream()
                    .map(tweetsMapper::toResponseDto)
                    .toList();
        }
        throw new TweetsNotFoundException("Twit bulunamadı, id : " + id);
    }

    @Override
    public UsersResponseDto findByEmail(String email) {
        Users user = usersRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı, email: " + email));
        return mapper.toResponseDto(user);
    }

}
