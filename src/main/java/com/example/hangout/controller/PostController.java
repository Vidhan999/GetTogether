package com.example.hangout.controller;

import com.example.hangout.dto.CreatePostRequest;
import com.example.hangout.model.JoinResponse;
import com.example.hangout.model.Post;
import com.example.hangout.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping("/create")
    public ResponseEntity<?> createPost(
            @RequestBody CreatePostRequest req,
            @RequestHeader("Authorization") String auth) {

        String token = auth.substring(7);
        return ResponseEntity.ok(postService.createPost(req, token));
    }

    @PostMapping("/{postId}/join")
    public ResponseEntity<?> joinPost(
            @PathVariable Long postId,
            @RequestHeader("Authorization") String auth) {

        String token = auth.substring(7);
        return ResponseEntity.ok(new JoinResponse(postService.joinPost(postId, token)));
    }

    @PostMapping("/{postId}/leave")
    public ResponseEntity<?> leavePost(
            @PathVariable Long postId,
            @RequestHeader("Authorization") String auth) {

        String token = auth.substring(7);
        return ResponseEntity.ok(new JoinResponse(postService.leavePost(postId, token)));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllPosts() {
        List<Post> posts = postService.getAllPosts();

        return ResponseEntity.ok(
                Map.of(
                        "message", "Posts fetched successfully",
                        "log", "Fetching all posts...",
                        "data", posts
                )
        );
    }


    @GetMapping("/mine")
    public ResponseEntity<?> getMyPosts(@RequestHeader("Authorization") String auth) {
        String token = auth.substring(7);
        return ResponseEntity.ok(postService.getMyPosts(token));
    }

    @GetMapping("/{postId}/participants")
    public ResponseEntity<?> getParticipants(@PathVariable Long postId) {
        return ResponseEntity.ok(postService.getParticipants(postId));
    }
}
