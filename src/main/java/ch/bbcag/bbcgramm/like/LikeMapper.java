package ch.bbcag.bbcgramm.like;

import ch.bbcag.bbcgramm.post.Post;

public class LikeMapper {

    public static Like fromDTO(LikeDTO dto) {
        Like like = new Like();
        like.setId(dto.getId());

        Post post = new Post();
        post.setId(dto.getPostId());
        like.setPost(post);

        return like;
    }

    public static LikeDTO toDTO(Like like) {
        LikeDTO dto = new LikeDTO();
        dto.setId(like.getId());;
        dto.setPostId(like.getPost().getId());

        return dto;
    }
}
