package ch.bbcag.bbcgramm.like;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LikeService {
    @Autowired
    private LikeRepository likeRepository;


    @Transactional
    public Like create(Like like) {
        return likeRepository.save(like);
    }

    @Transactional
    public void deleteById(Integer id) {
        likeRepository.deleteById(id);
    }

    public Like findById(Integer id) {
        return likeRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public List<Like> findAll() {
        return likeRepository.findAll();
    }

}
