package com.traffictest.board.publisher;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class BoardLikeChangePublisher {

    private final ChannelTopic topic;
    private final RedisPublisher redisPublisher;

    public void publisher(Long boardId) {
        redisPublisher.publisher(topic, boardId);
    }

    public void publishAsync(Long boardId){
        CompletableFuture.supplyAsync(() ->{
            redisPublisher.publisher(topic,boardId);
            return null;
        });
    }

}
