package com.grid07.backend_guardrail_system.repository;

import com.grid07.backend_guardrail_system.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Atomic increment (Can later be replaced with Redis)

    @Modifying
    @Query("""
            UPDATE Post p
            SET p.likeCount = p.likeCount + 1
            WHERE p.id = :postId
            """)
    int incrementLikeCount(Long postId);
}