package likelion.movie.review.sevice;

import likelion.movie.review.dto.ReviewCreateRequestDTO;
import likelion.movie.review.dto.ReviewResponseDTO;
import likelion.movie.domain.member.entity.Member;
import likelion.movie.domain.member.entity.Movie;
import likelion.movie.domain.member.entity.Review;
import likelion.movie.domain.member.repository.MemberRepository;
import likelion.movie.domain.movie.repository.MovieRepository;
import likelion.movie.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {

    private final MovieRepository movieRepository;
    private final MemberRepository memberRepository;
    private final ReviewRepository reviewRepository;

    @Transactional
    public Long createReview(Long memberId, Long movieId, ReviewCreateRequestDTO req) {
        Member member = memberRepository.findById(memberId).orElseThrow
                (() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "멤버를 찾을 수 없습니다."));

        Movie movie = movieRepository.findById(movieId).orElseThrow
                (() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "영화를 찾을 수 없습니다."));

        Review review = reviewRepository.save(Review.builder()
                .content(req.content())
                .member(member)
                .movie(movie)
                .build());

        return review.getId();
    }

    // 추가: 특정 영화의 리뷰 목록 조회
    public List<ReviewResponseDTO> getReviews(Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow
                (() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "영화가 존재하지 않습니다."));

        return reviewRepository.findAllByMovie_Id(movie.getId()).stream()
                .map(review -> new ReviewResponseDTO(
                        review.getId(),
                        review.getContent(),
                        review.getMember().getName(),   // author
                        review.getCreatedAt(),
                        review.getUpdatedAt()
                ))
                .toList();
    }

}