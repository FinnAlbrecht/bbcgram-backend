package ch.bbcag.bbcgramm.post;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(PostController.PATH)
public class PostController {

    public static final String PATH = "/posts";
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteById(@Valid @PathVariable Integer id) {
        try {
            postService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> findById(@Valid @PathVariable Integer id) {
        try {
            Post post = postService.findById(id);
            return ResponseEntity.ok(PostMapper.toDTO(post));
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody PostDTO postDTO) {
        try {
            Post post = PostMapper.fromDTO(postDTO);
            PostDTO postResponse = PostMapper.toDTO(postService.create(post));
            return ResponseEntity.status(HttpStatus.CREATED).body(postResponse);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
    }

    @PatchMapping("{id}")
    public ResponseEntity<?> update(@RequestBody PostDTO postDTO, @PathVariable Integer id) {
        try {
            Post toBeUpdated = PostMapper.fromDTO(postDTO);
            Post updated = postService.update(toBeUpdated, id);
            PostDTO response = PostMapper.toDTO(updated);
            return ResponseEntity.ok(response);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        try {
            List<Post> posts = postService.findAll();
            List<PostDTO> dtos = new ArrayList<>();
            for (Post post : posts) {
                dtos.add(PostMapper.toDTO(post));
            }
            return ResponseEntity.ok().body(dtos);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

    }


    @GetMapping("user/{id}")
    public ResponseEntity<?> findPostsById(@PathVariable Integer id) {
        try {
            List<Post> posts = postService.findPostByUserId(id);
            return ResponseEntity.ok(posts.stream().map(PostMapper::toDTO).toList());
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }


}
