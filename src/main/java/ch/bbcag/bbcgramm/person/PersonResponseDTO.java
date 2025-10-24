package ch.bbcag.bbcgramm.person;

import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PersonResponseDTO {

    private Integer id;
    @NotBlank
    private String email;
    private List<Integer> likesIds;
    private List<Integer> commentsIds;
    private List<Integer> rolesIds;
    private List<Integer> followed;
    private List<Integer> followers;
    private String name;
    private String bio;
    private String picture;
    private String Company;

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        PersonResponseDTO that = (PersonResponseDTO) object;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public List<Integer> getFollowed() {
        return followed;
    }

    public void setFollowed(List<Integer> followed) {
        this.followed = followed;
    }

    public List<Integer> getFollowers() {
        return followers;
    }

    public void setFollowers(List<Integer> followers) {
        this.followers = followers;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Integer> getLikesIds() {
        return likesIds;
    }

    public void setLikesIds(List<Integer> likesIds) {
        this.likesIds = likesIds;
    }

    public List<Integer> getCommentsIds() {
        return commentsIds;
    }

    public void setCommentsIds(List<Integer> commentsIds) {
        this.commentsIds = commentsIds;
    }

    public List<Integer> getRolesIds() {
        return rolesIds;
    }

    public void setRolesIds(List<Integer> rolesIds) {
        this.rolesIds = rolesIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getCompany() {
        return Company;
    }

    public void setCompany(String company) {
        Company = company;
    }
}