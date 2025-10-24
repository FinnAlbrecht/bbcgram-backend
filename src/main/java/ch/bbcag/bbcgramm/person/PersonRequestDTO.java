package ch.bbcag.bbcgramm.person;

import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.Objects;

public class PersonRequestDTO extends PersonResponseDTO {

    @NotBlank(message = "password is required")
    private String password;
    private Integer id;
    @NotBlank
    private String email;
    private List<Integer> rolesIds;
    private String name;
    private String bio;
    private String picture;
    private String Company;
    private List<Integer> followed;
    private List<Integer> followers;

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object .getClass()) return false;
        PersonRequestDTO that = (PersonRequestDTO) object;
        return Objects.equals(password, that.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(password);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public List<Integer> getRolesIds() {
        return rolesIds;
    }

    @Override
    public void setRolesIds(List<Integer> rolesIds) {
        this.rolesIds = rolesIds;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getBio() {
        return bio;
    }

    @Override
    public void setBio(String bio) {
        this.bio = bio;
    }

    @Override
    public String getPicture() {
        return picture;
    }

    @Override
    public void setPicture(String picture) {
        this.picture = picture;
    }

    @Override
    public String getCompany() {
        return Company;
    }

    @Override
    public void setCompany(String company) {
        Company = company;
    }

    @Override
    public List<Integer> getFollowed() {
        return followed;
    }

    @Override
    public void setFollowed(List<Integer> followed) {
        this.followed = followed;
    }

    @Override
    public List<Integer> getFollowers() {
        return followers;
    }

    @Override
    public void setFollowers(List<Integer> followers) {
        this.followers = followers;
    }
}