package com.traffictest.board.controller;

import com.traffictest.board.service.CommentLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/comments")
@RestController
@RequiredArgsConstructor
public class CommentLikeController {

    private final CommentLikeService commentLikeService;

    // 댓글 좋아요
    @PostMapping("/{id}/like")
    public String toggleLike(@PathVariable Long id, @RequestParam Long userId) {
        commentLikeService.toggleLike(id, userId);
        return "OK";
    }

    // 좋아요 개수 조회
    @GetMapping("/{id}/like-count")
    public long getLikeCount(@PathVariable Long id) {
        return commentLikeService.countLikes(id);
    }


}
