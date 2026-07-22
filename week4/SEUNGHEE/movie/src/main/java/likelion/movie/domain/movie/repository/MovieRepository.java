package likelion.movie.domain.movie.repository;

import likelion.movie.domain.member.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {

}