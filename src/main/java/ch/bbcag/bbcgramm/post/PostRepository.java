package ch.bbcag.bbcgramm.post;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {

    @Query("SELECT p FROM Post p WHERE p.profile.id = :id")
    List<Post> findPostByUserId(Integer id);
}
