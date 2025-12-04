package com.example.hangout.repository;

import com.example.hangout.model.PostParticipant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface PostParticipantRepository extends JpaRepository<PostParticipant, Long> {
    boolean existsByPostIdAndUserId(Long postId, Long userId);
    List<PostParticipant> findAllByPostId(Long postId);
    void deleteByPostIdAndUserId(Long postId, Long userId);
}


