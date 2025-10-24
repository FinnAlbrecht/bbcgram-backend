package ch.bbcag.bbcgramm.person;

import ch.bbcag.bbcgramm.comment.Comment;
import ch.bbcag.bbcgramm.like.Like;
import ch.bbcag.bbcgramm.role.Role;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PersonMapper {

    public static Person fromDTO(PersonRequestDTO dto) {
        Person person = new Person();

        person.setEmail(dto.getEmail());
        person.setId(dto.getId());
        person.setPassword(dto.getPassword());
        person.setName(dto.getName());
        person.setId(dto.getId());
        person.setCompany(dto.getCompany());
        person.setBio(dto.getBio());
        person.setPicture(dto.getPicture());
        // TEst




        if (dto.getCommentsIds() != null) {
            Set<Comment> comments = dto.getCommentsIds().stream().map(id -> {
                Comment comment = new Comment();
                comment.setId(id);
                return comment;
            }).collect(Collectors.toSet());
            person.setComments(comments);
        }

        if (dto.getLikesIds() != null) {
            Set<Like> likes = dto.getLikesIds().stream().map(id -> {
                Like like = new Like();
                like.setId(id);
                return like;
            }).collect(Collectors.toSet());
            person.setLikes(likes);
        }

        if (dto.getFollowed() != null) {
            Set<Person> followed = dto.getFollowed().stream().map(id -> {
                Person personfollowed = new Person();
                personfollowed.setId(id);
                return personfollowed;
            }).collect(Collectors.toSet());
            person.setFollowed(followed);
        }

        if (dto.getFollowers() != null) {
            Set<Person> followers = dto.getFollowers().stream().map(id -> {
                Person follower = new Person();
                follower.setId(id);
                return follower;
            }).collect(Collectors.toSet());
            person.setFollowers(followers);
        }

        if (dto.getRolesIds() != null) {
            Set<Role> roles = dto.getRolesIds().stream().map(id -> {
                Role role = new Role();
                role.setId(id);
                return role;
            }).collect(Collectors.toSet());
            person.setAssignedRoles(roles);
        }

        return person;
    }


    public static PersonResponseDTO toDTO(Person person) {
        PersonResponseDTO dto = new PersonResponseDTO();

        dto.setId(person.getId());
        dto.setEmail(person.getEmail());
        dto.setBio(person.getBio());
        dto.setName(person.getName());
        dto.setCompany(person.getCompany());
        dto.setPicture(person.getPicture());


        if (person.getComments() != null) {
            List<Integer> commentIds = person.getComments().stream().map(Comment::getId).toList();
            dto.setCommentsIds(commentIds);
        }

        if (person.getFollowed() != null) {
            List<Integer> followed = person.getFollowed()
                    .stream()
                    .map(Person::getId)
                    .toList();
            dto.setFollowed(followed);
        }

        if (person.getFollowers() != null) {
            List<Integer> followers = person.getFollowers()
                    .stream()
                    .map(Person::getId)
                    .toList();
            dto.setFollowers(followers);
        }

        if (person.getAssignedRoles() != null) {
            List<Integer> assignedRoles = person.getAssignedRoles()
                    .stream()
                    .map(Role::getId)
                    .toList();
            dto.setRolesIds(assignedRoles);
        }

        if (person.getLikes() != null) {
            List<Integer> likes = person.getLikes()
                    .stream()
                    .map(Like::getId)
                    .collect(Collectors.toList());
            dto.setLikesIds(likes);
        }

        if (person.getFollowers() != null) {
            List<Integer> followersId = person.getFollowers()
                    .stream()
                    .map(Person::getId)
                    .collect(Collectors.toList());
            dto.setFollowers(followersId);
        }

        if (person.getFollowed() != null) {
            List<Integer> followedPersonsId = person.getFollowed()
                    .stream()
                    .map(Person::getId)
                    .collect(Collectors.toList());
            dto.setFollowed(followedPersonsId);
        }

        return dto;
    }
}
