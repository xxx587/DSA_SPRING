package net.datasa.web5.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardDetailResponse {
	int boardNum;
	String title;
	String contents;
	String memberId;
	String memberName;
	int viewCount;
	int likeCount;
	LocalDateTime createDate;
	LocalDateTime updateDate;
}
