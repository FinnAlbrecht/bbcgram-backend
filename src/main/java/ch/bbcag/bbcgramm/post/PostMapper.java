package ch.bbcag.bbcgramm.post;

import ch.bbcag.bbcgramm.comment.Comment;
import ch.bbcag.bbcgramm.like.Like;
import ch.bbcag.bbcgramm.person.Person;

import java.util.Set;
import java.util.stream.Collectors;


public class PostMapper {

    public static Post fromDTO(PostDTO dto) {
        Post post = new Post();
        post.setId(dto.getId());
        post.setContent(dto.getContent());
        post.setCreatedAt(dto.getCreatedAt());
        post.setUpdatedAt(dto.getUpdatedAt());
        post.setPicture(dto.getPicture());

        Person person = new Person();
        person.setId(dto.getPersonId());
        post.setPerson(person);

        if (dto.getCommentIds() != null) {
            Set<Comment> comments = dto.getCommentIds().stream().map(id -> {
                Comment comment = new Comment();
                comment.setId(id);
                return comment;
            }).collect(Collectors.toSet());
            post.setComments(comments);
        }

        if (dto.getLikeIds() != null) {
            Set<Like> likes = dto.getLikeIds().stream().map(id -> {
                Like like = new Like();
                like.setId(id);
                return like;
            }).collect(Collectors.toSet());
            post.setLikes(likes);
        }

        return post;
    }

    public static PostDTO toDTO(Post post) {
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setContent(post.getContent());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setUpdatedAt(post.getUpdatedAt());
        dto.setPicture(post.getPicture());
        dto.setPersonId(post.getPerson().getId());

        if (post.getComments() != null) {
            Set<Integer> commentIds = post.getComments().stream().map(Comment::getId).collect(Collectors.toSet());
            dto.setCommentIds(commentIds);
        }

        if (post.getLikes() != null) {
            Set<Integer> likeIds = post.getLikes().stream().map(Like::getId).collect(Collectors.toSet());
            dto.setLikeIds(likeIds);
        }

        return dto;
    }
}
