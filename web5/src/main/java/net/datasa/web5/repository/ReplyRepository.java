package net.datasa.web5.repository;

import net.datasa.web5.domain.entity.ReplyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReplyRepository extends JpaRepository<ReplyEntity, Integer> {

	// Spring Data JPA
	// 메서드 이름을 기반으로 하여 쿼리를 생성
	// 메서드 이름을 분석하여 조회 조건을 자동으로 생성한다

	/*
	* 기본 형식
	* findBy + 필드명 + 조건
	*
	* 1. 단일조건
	* 	findByTitle(String title)
	* 2. 조건 여러개 결합
	* 	findByTitleAndContents(String title, String contents)
	* 3. 부분검색 (like)
	* 	findByTitleContaining(String keyword) // title like %keyword%
	* 4. 정렬조건 + 페이징
	*
	* 주의사항
	* - 메서드 이름은 sql이 아님
	* - 선언된 메서드만 쿼리로 생성함
	* */

	List<ReplyEntity> findByBoard_BoardNum(int boardNum);
}
