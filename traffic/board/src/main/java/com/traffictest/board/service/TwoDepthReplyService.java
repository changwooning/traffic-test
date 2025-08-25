package com.traffictest.board.service;

import com.traffictest.entity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class TwoDepthReplyService {

    private final TwoDepthCommentRepository twoDepthCommentRepository;
    private final UserRepository userRepository;

    public List<TwoDepthComment> findAll() {
        return twoDepthCommentRepository.findAll();
    }

    public void init(int count) {
        int counter = 0;
        List<User> users = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            users.add(User.builder()
                    .username("user " + i)
                    .build());
        }
        userRepository.saveAll(users);

        while (counter < count) {
            List<TwoDepthReply> replies = new ArrayList<>();

            TwoDepthComment comment = TwoDepthComment.builder()
                    .content("content =" + counter)
                    .writer(users.get(counter++ % 10))
                    .build();

            for (int i = 0; i < 50; i++) {
                TwoDepthReply reply = TwoDepthReply.builder()
                        .content("content =" + counter)
                        .writer(users.get(counter++ % 10))
                        .build();
                replies.add(reply);
            }

            comment.setReplyList(replies);
            twoDepthCommentRepository.save(comment);
        }
    }

    public void enhancedInit(int count) {
        int counter = 0;

        List<User> users = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            users.add(User.builder()
                    .username("user  " + i)
                    .build());
        }

        userRepository.saveAll(users);

        while (counter < count) {

            // 댓글 생성
            TwoDepthComment comment = TwoDepthComment.builder()
                    .content("content =" + counter)
                    .writer(users.get(count++ % 10))
                    .build();

            List<TwoDepthReply> replies = new ArrayList<>();
            // 1차 답글 3개
            for (int i = 0; i < 3; i++) {
                TwoDepthReply reply = TwoDepthReply.builder()
                        .content("content1 =" + counter)
                        .writer(users.get(count++ % 10))
                        .build();

                replies.add(reply);

                // 2차 댓글 2개씩
                for (int j = 0; j < 2; j++) {
                    TwoDepthReply childReply = TwoDepthReply.builder()
                            .content("content2 =" + counter)
                            .writer(users.get(counter++ % 10))
                            .parent(reply)  // 부모지정
                            .build();
                    reply.getChildren().add(childReply);
                }
            }
            comment.setReplyList(replies);
            twoDepthCommentRepository.save(comment);

        }


    }
}
