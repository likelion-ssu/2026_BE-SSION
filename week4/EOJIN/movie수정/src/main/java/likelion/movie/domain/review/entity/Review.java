package likelion.movie.domain.review.entity;

import jakarta.persistence.*;
import likelion.movie.domain.member.entity.Member;
import likelion.movie.domain.movie.dto.MovieUpdateRequestDTO;
import likelion.movie.domain.movie.entity.Movie;
import likelion.movie.domain.review.dto.ReviewUpdateRequestDTO;
import likelion.movie.global.common.entity.BaseEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Review extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition="TEXT")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @Builder
    public Review(String content, Movie movie, Member member) {
        this.content = content;
        this.movie = movie;
        this.member = member;
    }

    public void updateReviewPut(ReviewUpdateRequestDTO req) {
        this.content = req.content();

    }

    public void updateReviewPatch(ReviewUpdateRequestDTO req) {
        if (req.content() != null) this.content = req.content();

    }

}