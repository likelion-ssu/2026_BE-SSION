package likelion.movie.review.repository;

import likelion.movie.domain.member.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // findAll() 대신 movieId 기준 파생 쿼리 메서드
    List<Review> findAllByMovie_Id(Long movieId);
}