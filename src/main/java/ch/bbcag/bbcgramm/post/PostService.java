package ch.bbcag.bbcgramm.post;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional
    public Post create(Post post) {
        post.setCreatedAt(LocalDateTime.now()); // Setting the creation date
        return postRepository.save(post);
    }

    @Transactional
    public void deleteById(Integer id) {
        postRepository.deleteById(id);
    }

    public Post findById(Integer id) {
        return postRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    @Transactional
    public Post update(Post changingPost, Integer id) {
        Post existingPost = findById(id);
        mergePost(existingPost, changingPost);
        postRepository.save(existingPost);
        return existingPost;
    }

    private void mergePost(Post existingPost, Post changingPost) {
        if (changingPost.getUpdatedAt() != null) {
            existingPost.setUpdatedAt(changingPost.getUpdatedAt());
        } else {
            existingPost.setUpdatedAt(LocalDateTime.now());
        }

        if (changingPost.getContent() != null) {
            existingPost.setContent(changingPost.getContent());
        }
        if (changingPost.getPicture() != null) {
            existingPost.setPicture(changingPost.getPicture());
        }
    }

    public List<Post> findPostByUserId(Integer id) {
        return postRepository.findPostByUserId(id);
    }
}
