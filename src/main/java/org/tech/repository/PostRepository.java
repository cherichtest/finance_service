package org.tech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tech.entity.Post;
import org.tech.entity.enums.Category;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {

    Optional<Post> findByIdAndUserUsername(UUID id, String username);

    void deleteByIdAndUserUsername(UUID id, String username);

    List<Post> findByUserUsername(String username);

    List<Post> findByUserUsernameAndCreatedAtBetween(String username, Instant start, Instant end);

    List<Post> findByUserUsernameAndCategory(String username, Category category);
}