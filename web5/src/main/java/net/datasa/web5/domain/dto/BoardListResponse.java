package net.datasa.web5.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.datasa.web5.domain.entity.BoardEntity;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardListResponse {
	int boardNum;
	String title;
	String memberName;
	int viewCount;
	LocalDateTime createDate;

	public static BoardListResponse fromEntity(BoardEntity entity){
		return BoardListResponse.builder()
				.boardNum(entity.getBoardNum())
				.title(entity.getTitle())
				.memberName(entity.getMember().getMemberName())
//				.viewCount(entity.getViewCount())
				.viewCount(entity.getViewCount() != null ? entity.getViewCount() : 0)
				.createDate(entity.getCreateDate())
				.build();
	}
}
