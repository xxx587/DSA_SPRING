package net.datasa.web5.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "web5_board")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class BoardEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "board_num")
	private Integer boardNum;

	@Column(name = "title", nullable = false, length = 1000)
	private String title;

	@Column(name = "contents", nullable = false, columnDefinition = "text")
	private String contents;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "member_id", referencedColumnName = "member_id")
	private MemberEntity member;

	@Builder.Default
	@Column(name = "view_count", columnDefinition = "int default 0")
	private Integer viewCount = 0;

	@Builder.Default
	@Column(name = "like_count", columnDefinition = "int default 0")
	private Integer likeCount = 0;

	@Column(name = "create_date", columnDefinition=" TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	@CreatedDate
	private LocalDateTime createDate;

	@Column(name = "update_date", columnDefinition=" TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
	@LastModifiedDate
	private LocalDateTime updateDate;
}
