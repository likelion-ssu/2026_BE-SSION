package likelion.movie.domain.member.entity;

import jakarta.persistence.*;
import likelion.global.common.entity.BaseEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 50, unique = true)
    private String email;


    @Builder
    public Member(String name, String email, String phone, String profileImageUrl) {
        this.name = name;
        this.email = email;
    }

    public void updateMember(Member member) {
        this.name = member.getName();
        this.email = member.getEmail();
    }
}