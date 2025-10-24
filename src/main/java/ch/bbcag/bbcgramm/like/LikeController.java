package ch.bbcag.bbcgramm.like;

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
@RequestMapping(LikeController.PATH)
public class LikeController {
    public static final String PATH = "/likes";


    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }


    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteById(@Valid @PathVariable Integer id) {
        try {
            likeService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> findById(@Valid @PathVariable Integer id) {
        try {
            Like like = likeService.findById(id);
            return ResponseEntity.ok(LikeMapper.toDTO(like));
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        List<Like> persons = likeService.findAll();
        List<LikeDTO> dtos = persons.stream()
                .map(LikeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody LikeDTO likeDTO) {
        try {
            Like like = LikeMapper.fromDTO(likeDTO);
            LikeDTO ticketResponse = LikeMapper.toDTO(likeService.create(like));
            return ResponseEntity.status(HttpStatus.CREATED).body(ticketResponse);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
    }
}
