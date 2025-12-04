package com.example.hangout.service;

import com.example.hangout.dto.CreatePostRequest;
import com.example.hangout.model.CustomerInfo;
import com.example.hangout.model.Post;
import com.example.hangout.model.PostParticipant;
import com.example.hangout.repository.CustomerInfoRepository;
import com.example.hangout.repository.PostParticipantRepository;
import com.example.hangout.repository.PostRepository;
import com.example.hangout.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor


public class PostService {

    private final PostRepository postRepo;
    private final PostParticipantRepository participantRepo;
    private final CustomerInfoRepository userRepo;
    private final JwtUtil jwtUtil;

    // ---------------- CREATE POST ----------------
    public Post createPost(CreatePostRequest req, String token) {
        String email = jwtUtil.getEmailFromToken(token);
        CustomerInfo user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = Post.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .location(req.getLocation())
                .eventDate(req.getEventDate())
                .capacity(req.getCapacity())
                .createdBy(user)
                .build();

        return postRepo.save(post);
    }

    // ---------------- JOIN POST ----------------
    public String joinPost(Long postId, String token) {
        String email = jwtUtil.getEmailFromToken(token);
        CustomerInfo user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (participantRepo.existsByPostIdAndUserId(postId, user.getId())) {
            return "Already joined";
        }

        if (post.getCapacity() != null) {
            long count = participantRepo.findAllByPostId(postId).size();
            if (count >= post.getCapacity()) {
                return "Event is full";
            }
        }

        PostParticipant pp = PostParticipant.builder()
                .post(post)
                .user(user)
                .build();

        participantRepo.save(pp);
        return "Successfully joined";
    }

    // ---------------- LEAVE POST ----------------
    public String leavePost(Long postId, String token) {
        String email = jwtUtil.getEmailFromToken(token);
        CustomerInfo user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!participantRepo.existsByPostIdAndUserId(postId, user.getId())) {
            return "You are not part of this event";
        }

        participantRepo.deleteByPostIdAndUserId(postId, user.getId());
        return "Left the event";
    }

    // ---------------- GET ALL POSTS ----------------
    public List<Post> getAllPosts() {
        return postRepo.findAll();
    }

    // ---------------- GET MY POSTS ----------------
    public List<Post> getMyPosts(String token) {
        String email = jwtUtil.getEmailFromToken(token);
        CustomerInfo user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepo.findByCreatedById(user.getId());
    }

    // ---------------- GET PARTICIPANTS FOR A POST ----------------
    public List<CustomerInfo> getParticipants(Long postId) {
        return participantRepo.findAllByPostId(postId)
                .stream()
                .map(PostParticipant::getUser)
                .toList();
    }
}

