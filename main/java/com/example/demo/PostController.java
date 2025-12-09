package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/posts")
@CrossOrigin
public class PostController {
    private final List<Post> postList = new ArrayList<>();

    @PostMapping("")
    public ResponseEntity<Post> createPost(@RequestBody Post post){
        post.setId((long) postList.size());
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());
        postList.add(post);
        return ResponseEntity.ok(post);
    }

    @GetMapping("")
    public ResponseEntity<Post> getPosts(){
        return ResponseEntity.ok((Post) postList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostId(@PathVariable Long id){
        return ResponseEntity.ok(postList.get(Math.toIntExact(id)));


    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @RequestBody Post message){
        message.setId(id);
        postList.set(Math.toIntExact(id), message);
        return ResponseEntity.ok(message);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id){
        postList.remove(id);
        return ResponseEntity.noContent().build();

    }

    @DeleteMapping("")
    public ResponseEntity<Post> deleteAllPosts(){
        postList.clear();
        return ResponseEntity.noContent().build();

    }

    @GetMapping("count")
    public ResponseEntity<Integer> countPosts(){
        return ResponseEntity.ok(postList.size());
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<List<Post>> getAllAuthors(@PathVariable String author){
        List<Post> authorsPosts = new ArrayList<>();
        for(Post post: postList){
            if(post.getAuthor().equals(author)){
                authorsPosts.add(post);
            }
        }
        return ResponseEntity.ok(authorsPosts);
    }


}
