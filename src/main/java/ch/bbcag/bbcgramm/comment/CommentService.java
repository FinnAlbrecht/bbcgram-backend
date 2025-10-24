package ch.bbcag.bbcgramm.comment;

import ch.bbcag.bbcgramm.person.PersonRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    @Transactional
    public Comment create(Comment comment) {
        Comment newComment = commentRepository.save(comment);
        newComment.setProfile(personRepository.findById(newComment.getProfile().getId()).get());
        return newComment;
    }

    @Transactional
    public void deleteById(Integer id) {
        commentRepository.deleteById(id);
    }

    public Comment findById(Integer id) {
        return commentRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public List<Comment> findAll() {
        return commentRepository.findAll();
    }

    @Transactional
    public Comment update(Comment changingComment, Integer id) {
        Comment existingComment = findById(id);
        mergeComment(existingComment, changingComment);
        commentRepository.save(existingComment);
        return existingComment;
    }

    private void mergeComment(Comment existingComment, Comment changingComment) {
        if (changingComment.getContent() != null) {
            existingComment.setContent(changingComment.getContent());
        }
        if (changingComment.getCreatedAt() != null) {
            existingComment.setCreatedAt(changingComment.getCreatedAt());
        }
    }


    public List<Comment> findByPostId(Integer postId) {
        return commentRepository.findByPostId(postId);
    }
}
