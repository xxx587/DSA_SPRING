package net.datasa.web2.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO? Data Transfer Object / 데이터 전송 객체
 * - 계층간 데이터를 주고받기위한 데이터 구조
 * - 엔티티 내부 구조를 노출하지 않기 위해서 사용
 * - 자동 생성되는 내부 값, 대용량 데이터 필드가 노출 안되게
 * - 사용자가 필요한 정보만!
 */
@Data
public class UserRequest {

	// 검증 어노테이션
	@NotBlank(message = "아이디는 필수항목입니다.")
	private String id;
	@NotBlank(message = "이름은 필수항목입니다.")
	private String name;
	@Email(message = "이메일 형식이 올바르지 않습니다.")
	@NotBlank(message = "이메일은 필수항목입니다.")
	private String email;
	@Size(min=4, message = "비번은 4글자 이상이어야 합니다.")
	private String password;
//	@Min(value = 1, message = "나이는 1 이상이어야 합니다.")
//	private int age;

}
