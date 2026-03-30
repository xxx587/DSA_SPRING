package net.datasa.web4.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@EntityListeners(AuditingEntityListener.class) //엔티티의 생성, 수정, 시점 정보를 자동으로 기록(클래스에 부여)
@Entity
@Table(name = "guestbook")
@Data //Getter Setter toString Hashcode equals
@NoArgsConstructor //기본 생성자
@AllArgsConstructor //모든 필드 받는 생성자
@Builder //Builder 패턴 사용
public class GuestbookEntity {
	
	@Id //primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) //자동증가 키
	@Column(name = "num") //컬럼 지정
	Integer num; //글 번호
	
	@Column(name = "name", nullable = false, length = 100)
	String name; //작성자 이름
	
	@Column(name = "password", nullable = false, length = 200)
	String password; //이름
	
	@Column(name = "message", nullable = false, columnDefinition = "text")
	String message; //방명록 내용
	
	
	@CreatedBy // 누가 최초로 만들었는지
	@LastModifiedBy // 누가 수정했는지
	@LastModifiedDate //마지막 수정 시 자동 기록
	//필드에 어노테이션잉 부여되어 있으면 겂을 자동으로 채운다
	@CreatedDate //만들어 졌을 때(최초 저장 시)의 시간 고정 (@EntityListeners를 클래스에 적용해야함)
	@Column(name = "inputdate")
	LocalDateTime inputdate; //레코드가 생성된 시간

}
