package net.datasa.web5.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 댓글정보 엔티티
 */
@Table(name = "web5_reply")
@Entity
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReplyEntity {

	// 기본키
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "reply_num")
	private Integer replyNum;

	// 게시글 정보
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "board_num", referencedColumnName = "board_num")
	private BoardEntity board;

	// 작성자 정보
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "member_id", referencedColumnName = "member_id")
	private MemberEntity member;

	// 댓글 내용
	@Column(name = "contents", nullable = false, length = 2000)
	private String contents;

	// 작성시간
	@CreatedDate
	@Column(name = "create_date", columnDefinition = "timestamp default current_timestamp")
	private LocalDateTime createDate;
}
