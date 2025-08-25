package com.traffictest.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Table(indexes = {
        @Index(name = "infinity_comment_createdAt_idx",columnList = "createdAt")
})
@Builder
@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class InfinityComment {

    // 내가 해봄 .. 도움 받음
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//
//    private String content;
//
//    // 댓글 작성 (User 엔티티와 연관)
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "writer_id")
//    private User writer;
//
//    // 부모 댓글 (대댓글 구조)
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "parent_id")
//    private InfinityComment parent;
//
//    // 자식 댓글 리스트 (양방향 매핑)
//    @OneToMany(mappedBy = "parent" , cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<InfinityComment> children = new ArrayList<>();

    // 선생님

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private InfinityComment parent;

    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "writer_id",nullable = false)
    private User writer;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;




}
