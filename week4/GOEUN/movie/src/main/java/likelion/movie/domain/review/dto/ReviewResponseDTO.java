package likelion.movie.domain.review.dto;

import likelion.movie.domain.review.entity.Review;

import java.time.LocalDateTime;

public record ReviewResponseDTO(
        Long reviewId,
        String content,
        String author,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static ReviewResponseDTO from(Review review) {
        return new ReviewResponseDTO(
                review.getId(),
                review.getContent(),
                review.getMember().getName(),
                review.getCreatedAt(),
                review.getUpdatedAt()
        );
    }
}