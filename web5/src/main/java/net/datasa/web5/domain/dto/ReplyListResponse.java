package net.datasa.web5.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReplyListResponse {
	private Integer replyNum;
	private String contents;
	private String writerId;
	private String writerName;
	private LocalDateTime createDate;
}
