package ch.bbcag.bbcgramm.person;

import ch.bbcag.bbcgramm.FailedValidationException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @DeleteMapping("{id}")
    @Operation(summary = "Delete a Person")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Person was deleted successfully",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Person could not be deleted",
                    content = @Content)
    })
    public ResponseEntity<?> deleteById(@PathVariable @Valid Integer id) {
        try {
            personService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person to delete was not found");
        }
    }


    @GetMapping("{id}")
    @Operation(summary = "Get a Person")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Person found",
                    content = @Content(schema = @Schema(implementation = PersonRequestDTO.class))),
            @ApiResponse(responseCode = "400", description = "Person was not found",
                    content = @Content)
    })
    public ResponseEntity<?> findById(@PathVariable @Valid Integer id) {
        try {
            Person person = personService.findById(id);
            PersonResponseDTO personDTO = PersonMapper.toDTO(person);
            return ResponseEntity.ok(personDTO);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person was not found");
        }
    }

    @PatchMapping("{id}")
    @Operation(summary = "Update a Person")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Person was updated successfully",
                    content = @Content(schema = @Schema(implementation = PersonRequestDTO.class))),
            @ApiResponse(responseCode = "404", description = "Person was not found",
                    content = @Content),
            @ApiResponse(responseCode = "409", description = "There was a conflict while updating the Person",
                    content = @Content)
    })
    public ResponseEntity<?> update(@RequestBody PersonRequestDTO person, @PathVariable Integer id) {
        try {
            Person savedPerson = personService.update(PersonMapper.fromDTO(person), id);
            PersonResponseDTO personDTO = PersonMapper.toDTO(savedPerson);
            return ResponseEntity.ok(personDTO);
        } catch (FailedValidationException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Person could not be updated");
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person to update was not found");
        }
    }


    @GetMapping
    @Operation(summary = "Get all persons.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Persons found",
                    content = @Content(schema = @Schema(implementation = PersonResponseDTO.class)))
    })
    public ResponseEntity<?> findAll() {
        List<Person> persons = personService.findAll();

        return ResponseEntity.ok(persons.stream().map(PersonMapper::toDTO).toList());
    }










    @DeleteMapping("/followed")
    @Operation(summary = "Unfollow a Person")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Unfollowed successfully",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "could not be unfollow",
                    content = @Content)
    })
    public ResponseEntity<?> unFollow(@RequestBody FollowDTO followDTO) {
        try {
            personService.unFollow(followDTO);
            return ResponseEntity.noContent().build();
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Never Followed");
        }
    }


    @GetMapping("/followed")
    @Operation(summary = "Get a all Followers")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Followers found",
                    content = @Content(schema = @Schema(implementation = PersonRequestDTO.class))),
            @ApiResponse(responseCode = "400", description = "Followers was not found",
                    content = @Content)
    })
    public ResponseEntity<?> findAllFollowers(@RequestBody FollowDTO followDTO) {
        try {
            List<Person> followerIds = personService.getAllFollower(followDTO.getFollowedUserId());
            return ResponseEntity.ok(followerIds); // TODO mapping
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Follower was not found");
        }
    }


    @PostMapping("/followed")
    public ResponseEntity<?> follow(@RequestBody FollowDTO followDTO) {
        try {
            personService.follow(followDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(followDTO);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
    }

}
