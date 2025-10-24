package ch.bbcag.bbcgramm.comment;

import ch.bbcag.bbcgramm.person.Person;
import ch.bbcag.bbcgramm.person.PersonMapper;
import ch.bbcag.bbcgramm.post.Post;


public class CommentMapper {

    public static Comment fromDTO(CommentDTO dto) {
        Comment comment = new Comment();
        comment.setId(dto.getId());
        comment.setContent(dto.getContent());
        comment.setCreatedAt(dto.getCreatedAt());

        Post post = new Post();
        post.setId(dto.getPostId());
        comment.setPost(post);


        if (dto.getPersonId() != null) {
            Person profile = new Person();
            profile.setId(dto.getPersonId());
            comment.setProfile(profile);
        }
        
        return comment;
    }

    public static CommentDTO toDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setPostId(comment.getPost().getId());

        if(comment.getProfile() != null) {
            dto.setProfile(PersonMapper.toDTO(comment.getProfile()));
        }
        return dto;
    }
}
