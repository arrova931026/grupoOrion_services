package mx.grupoorion.api.repository;

import mx.grupoorion.api.entity.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BlogPostRepository extends JpaRepository<BlogPost, Integer> {
    List<BlogPost> findByActivoTrueOrderByOrdenAsc();
}
