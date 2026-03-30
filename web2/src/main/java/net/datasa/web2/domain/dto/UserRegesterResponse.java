package net.datasa.web2.domain.dto;

import lombok.Data;

// 회원가입 결과창에 보여줄 값을 담은 객체
@Data
public class UserRegesterResponse {
	private String name;
	private String nickname;
}
