package net.datasa.web6.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web6.domain.entity.BoardEntity;
import net.datasa.web6.repository.BoardRepository;
import net.datasa.web6.repository.MemberRepository;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AjaxService {
	private final BoardRepository boardRepository;
	private final MemberRepository memberRepository;

	/**
	 * 추천수 증가 처리
	 * @param num	추천수 증가시킬 글 번호
	 */
	@Transactional
	public int likeUp(int num){
		// 게시글 엔티티 불러오기
		BoardEntity board = boardRepository.findById(num)
				.orElseThrow(()->new EntityNotFoundException("없는게시글ㅋ ㅋ"));
		// 게시글 엔티티의 추천수 읽기
		int n = board.getCnt();
		n++;
		board.setCnt(n);
		return n;
	}

	/**
	 * 아이디 존재 여부 확인
	 * @param id 조회 할 아이디
	 * @return 아이디가 존재하면 true, 없으면=사용가능하면 false
	 */
	public boolean isDuplicate(String id) {
		return memberRepository.existsById(id);
	}
}
