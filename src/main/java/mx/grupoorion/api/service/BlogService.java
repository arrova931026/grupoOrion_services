package mx.grupoorion.api.service;

import mx.grupoorion.api.dto.BlogPostDto;
import mx.grupoorion.api.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    @Autowired
    private BlogPostRepository blogPostRepository;

    public List<BlogPostDto> getPosts() {
        return blogPostRepository.findByActivoTrueOrderByOrdenAsc().stream()
                .map(p -> new BlogPostDto(p.getId(), p.getEmoji(), p.getTag(),
                        p.getFecha(), p.getTitulo(), p.getExtracto(), p.getOrden()))
                .toList();
    }
}
