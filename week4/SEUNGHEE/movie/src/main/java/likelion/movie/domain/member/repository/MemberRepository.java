package likelion.movie.domain.member.repository;

import likelion.movie.domain.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
// 왼쪽은 엔티티, 오른쪽은 타입
// 어노테이션을 붙여주지 않아도 알아서 Bean으로 작동
public interface MemberRepository extends JpaRepository <Member, Long>{

    List<Member> findByNameAndEmail(String name, String email);
}
