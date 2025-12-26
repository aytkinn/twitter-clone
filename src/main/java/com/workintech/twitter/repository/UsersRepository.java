package com.workintech.twitter.repository;


import com.workintech.twitter.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users,Long> {
    @Query("SELECT u FROM Users u WHERE u.userName LIKE %:userName%")
    List<Users>  searchByName(@Param("userName") String name);

    @Query("SELECT u From Users u WHERE u.email = :email")
    Optional<Users> findByEmail(@Param("email") String email);
}
