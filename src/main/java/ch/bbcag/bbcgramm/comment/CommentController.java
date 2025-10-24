package ch.bbcag.bbcgramm.comment;


import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping(CommentController.PATH)
public class CommentController {

    public static final String PATH = "/comments";
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteById(@PathVariable @Valid Integer id) {
        try {
            commentService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> findById(@PathVariable @Valid Integer id) {
        try {
            Comment comment = commentService.findById(id);
            return ResponseEntity.ok(CommentMapper.toDTO(comment));
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("{id}")
    public ResponseEntity<?> update(@RequestBody @Valid CommentDTO commentDTO, @PathVariable Integer id) {
        try {
            Comment toBeUpdated = CommentMapper.fromDTO(commentDTO);
            Comment updated = commentService.update(toBeUpdated, id);
            CommentDTO responseDTO = CommentMapper.toDTO(updated);
            return ResponseEntity.ok(responseDTO);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }


    }

    @GetMapping
    public ResponseEntity<?> findAll(@RequestParam(required = false) Integer postId) {
        List<Comment> comments;
        if (postId != null) {
            comments = commentService.findByPostId(postId);
        } else {
            comments = commentService.findAll();
        }
        List<CommentDTO> dtos = comments.stream()
                .map(CommentMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping

    public ResponseEntity<?> create(@Valid @RequestBody CommentDTO commentDTO) {
        try {
            Comment comment = CommentMapper.fromDTO(commentDTO);
            CommentDTO commentResponse = CommentMapper.toDTO(commentService.create(comment));
            return ResponseEntity.status(HttpStatus.CREATED).body(commentResponse);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
    }

}
