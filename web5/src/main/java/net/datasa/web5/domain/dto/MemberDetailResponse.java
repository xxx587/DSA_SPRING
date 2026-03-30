package net.datasa.web5.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.datasa.web5.domain.entity.MemberEntity;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MemberDetailResponse {
	String memberId;
	String memberName;
	String email;
	String phone;
	String address;

	public static MemberDetailResponse fromEntity(MemberEntity entity){
		return MemberDetailResponse.builder()
				.memberId(entity.getMemberId())
				.memberName(entity.getMemberName())
				.email(entity.getEmail())
				.phone(entity.getPhone())
				.address(entity.getAddress())
				.build();
	}
}
