package com.traffictest.entity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentLikeRepository extends JpaRepository<CommentLike, Long> {

    boolean existsByCommentAndLikedBy(Comment comment, User user);

    void deleteByCommentAndLikedBy(Comment comment, User user);

    long countByComment(Comment comment);
}
