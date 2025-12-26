package com.workintech.twitter.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tweets",schema = "twitter")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
public class Tweets {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NotBlank
    @NotEmpty
    @Size(max = 280)
    @ToString.Exclude
    private String content;


    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant createdAt;


    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    @ToString.Exclude
    private Users users;

    @OneToMany(mappedBy = "tweets", cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<Comments> comments = new HashSet<>();

    @ManyToMany(mappedBy = "likedTweet")
    private Set<Users> likedByUser= new HashSet<>();

    @ManyToMany(mappedBy = "retweetedTweets")
    private Set<Users> retweetedByUsers = new HashSet<>();

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }


}
