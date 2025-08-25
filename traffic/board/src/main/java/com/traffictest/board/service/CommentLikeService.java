package com.traffictest.board.service;

import com.traffictest.entity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentLikeService {

    private final CommentLikeRepository commentLikeRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    // 좋아요 토글 (누르면 좋아요/ 다시 누르면 취소)
    @Transactional
    public void toggleLike(Long commentId, Long userId){
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("댓글을 찾을 수 없음. id:" + commentId));

        User user = userRepository.findById(userId)
                .orElseThrow(()-> new IllegalArgumentException("유저를 찾을 수 없음. id:" + userId));

        boolean exists = commentLikeRepository.existsByCommentAndLikedBy(comment,user);

        if(exists){
            commentLikeRepository.deleteByCommentAndLikedBy(comment,user);
        }else{
            // 처음이면 저장하고
            CommentLike like = CommentLike.builder()
                    .comment(comment)
                    .likedBy(user)
                    .build();
            commentLikeRepository.save(like);
        }
    }

    @Transactional(readOnly = true)
    public long countLikes(Long commentId){
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("댓글을 찾을 수 없음. id: " + commentId));
        return commentLikeRepository.countByComment(comment);
    }

}
