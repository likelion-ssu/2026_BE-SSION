package likelion.movie.review.controller;

import likelion.movie.review.dto.ReviewCreateRequestDTO;
import likelion.movie.review.dto.ReviewCreateResponseDTO;
import likelion.movie.review.dto.ReviewResponseDTO;
import likelion.movie.review.sevice.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/movies/{movie_id}/members/{member_id}/reviews")
    public ResponseEntity<ReviewCreateResponseDTO> createReview(@PathVariable("member_id") Long memberId,
                                                                @PathVariable("movie_id") Long movieId,
                                                                @RequestBody ReviewCreateRequestDTO req) {
        Long reviewId = reviewService.createReview(memberId, movieId, req);
        return ResponseEntity.ok(new ReviewCreateResponseDTO(reviewId));
    }

    // 추가: 특정 영화의 리뷰 목록 조회
    @GetMapping("/movies/{movie_id}/reviews")
    public ResponseEntity<List<ReviewResponseDTO>> getReviews(@PathVariable("movie_id") Long movieId) {
        return ResponseEntity.ok(reviewService.getReviews(movieId));
    }

}