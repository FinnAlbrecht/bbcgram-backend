package ch.bbcag.bbcgramm.like;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LikeDTO {
    @NotNull(message = "Like id is missing")
    private Integer id;
    @NotNull(message = "user Id in Like is required")
    private Integer userId;
    @NotNull(message = "PostId is required")
    private Integer postId;
    @NotBlank(message = "CreatAt at in Like can't be missing")
    private String createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

}
