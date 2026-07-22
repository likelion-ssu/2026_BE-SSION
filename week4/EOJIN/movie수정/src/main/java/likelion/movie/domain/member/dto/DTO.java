package likelion.movie.domain.member.dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class DTO {


    // 기본적으로 엔티티에서 검증하는 것보다 DTO에서 검증하는게 나음.
}


// DTO는 자유롭게 만들어줘도 됨. 이 DTO는 자동 생성 막아주는 역할.