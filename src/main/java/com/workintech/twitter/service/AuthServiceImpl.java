package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.RegisterRequestDto;
import com.workintech.twitter.dto.response.RegisterResponseDto;
import com.workintech.twitter.entity.Role;
import com.workintech.twitter.entity.Users;
import com.workintech.twitter.exceptions.UsersAlreadyREgisteredExceptions;
import com.workintech.twitter.repository.RoleRepository;
import com.workintech.twitter.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService{
    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public RegisterResponseDto register(RegisterRequestDto registerRequestDto) {
        Optional<Users> optionalUsers = usersRepository.findByEmail(registerRequestDto.email());
        if (optionalUsers.isPresent())
            throw new UsersAlreadyREgisteredExceptions("Email already registered!");

        String encodedPassword = passwordEncoder.encode(registerRequestDto.password());
        Role userRole = roleRepository.getRoleByAuthority("USER");

        Users users = new Users();
        users.setUserName(registerRequestDto.userName());
        users.setPassword(encodedPassword);
        users.setEmail(registerRequestDto.email());
        users.setRoles(Set.of(userRole));
        usersRepository.save(users);
        return new RegisterResponseDto(registerRequestDto.email(),"Kullanıcı Başarıyla kaydedildi");
    }
}
