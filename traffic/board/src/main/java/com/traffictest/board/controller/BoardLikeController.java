package com.traffictest.board.controller;

import com.traffictest.board.service.BoardLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/like")
@RestController
@RequiredArgsConstructor
public class BoardLikeController {

    private final BoardLikeService boardLikeService;

    // todo : toggle api (param : boardID, userId)
    @GetMapping("/toggle")
    public void switchBoardLikeState(@RequestParam Long boardId, @RequestParam Long userId) {
        boardLikeService.switchLikeState(boardId, userId);
    }

    @GetMapping("/toggle-transaction")
    public void switchBoardLikeStateWithTransaction(@RequestParam Long boardId, @RequestParam Long userId) {
        boardLikeService.switchLikeState(boardId, userId);
//        boardLikeService.switchLikeState(boardId, userId);
    }

    @GetMapping("/toggle-transaction-lock")
    public void switchBoardLikeStateWithTransactionWithLock(@RequestParam Long boardId, @RequestParam Long userId) {
        boardLikeService.switchLikeStateWithTransactionWithLock(boardId, userId);
    }

    @GetMapping("/toggle-publisher")
    public void togglePublisher(@RequestParam Long boardId, @RequestParam Long userId) {
        boardLikeService.switchLikeStateWithPublisher(boardId, userId);
    }

    @GetMapping("/toggle-async-publisher")
    public void togglePublisherAsync(@RequestParam Long boardId, @RequestParam Long userId) {
        boardLikeService.switchLikeStateWithAsyncPublisher(boardId, userId);
    }




}
