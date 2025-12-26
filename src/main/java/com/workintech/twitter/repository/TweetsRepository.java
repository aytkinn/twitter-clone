package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Tweets;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TweetsRepository extends JpaRepository<Tweets,Long> {
    @Query("SELECT DISTINCT t FROM Tweets t " +
           "LEFT JOIN FETCH t.likedByUser " +
           "LEFT JOIN FETCH t.comments c " +
           "LEFT JOIN FETCH c.users " +
           "WHERE t.users.id = :userId")
    List<Tweets> findByUserId(@Param("userId") Long userId);
}
