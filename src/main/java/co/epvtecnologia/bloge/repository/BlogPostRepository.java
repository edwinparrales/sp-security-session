package co.epvtecnologia.bloge.repository;

import co.epvtecnologia.bloge.entity.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogPostRepository extends JpaRepository<BlogPost,Integer> {
}
