package ch.bbcag.bbcgramm.comment;

import ch.bbcag.bbcgramm.person.PersonResponseDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class CommentDTO {
    private Integer id;
    @NotBlank(message = "Content (Text) can't be missing")
    private String content;
    private LocalDateTime createdAt;
    @NotNull(message = "postId is missing")
    private Integer postId;

    @NotNull(message = "personId is missing")
    private Integer personId;

    private PersonResponseDTO profile;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public PersonResponseDTO getProfile() {
        return profile;
    }

    public void setProfile(PersonResponseDTO profile) {
        this.profile = profile;
    }

    public Integer getPersonId() {
        return personId;
    }

    public void setPersonId(Integer personId) {
        this.personId = personId;
    }
}
