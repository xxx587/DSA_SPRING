package net.datasa.web5.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.domain.dto.ReplyListResponse;
import net.datasa.web5.domain.dto.ReplyWriteRequest;
import net.datasa.web5.domain.entity.BoardEntity;
import net.datasa.web5.domain.entity.MemberEntity;
import net.datasa.web5.domain.entity.ReplyEntity;
import net.datasa.web5.repository.BoardRepository;
import net.datasa.web5.repository.MemberRepository;
import net.datasa.web5.repository.ReplyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class ReplyServiceImpl implements ReplyService {

	private final ReplyRepository replyRepository;
	private final BoardRepository boardRepository;
	private final MemberRepository memberRepository;

	/**
	 * 게시글 하나에 붙은 댓글들
	 *
	 * @param boardNum 댓글들을 불러오려고 하는 게시글 번호
	 * @return 특정 게시글에 달려있는 댓글들
	 */
	@Override
	public List<ReplyListResponse> getRepliesByBoardNum(int boardNum) {

		return replyRepository.findByBoard_BoardNum(boardNum).stream()
				.map(replyEntity -> new ReplyListResponse(
						replyEntity.getReplyNum(),
						replyEntity.getContents(),
						replyEntity.getMember().getMemberId(),
						replyEntity.getMember().getMemberName(),
						replyEntity.getCreateDate()
				))
				.toList();
	}

	/**
	 * 게시글 하나에 댓글 추가
	 *
	 * @param boardNum 댓글을 추가할 게시글
	 * @param request  댓글 추가 요청 객체
	 * @param memberId 댓글 작성자 아이디
	 */
	@Override
	public void write(int boardNum, ReplyWriteRequest request, String memberId) {
		MemberEntity memberEntity = memberRepository.findById(memberId)
				.orElseThrow(()->new EntityNotFoundException("존재하지 않는 사용자입니다"));
		BoardEntity boardEntity = boardRepository.findById(boardNum)
				.orElseThrow(()->new EntityNotFoundException("존재하지 않는 게시글입니다"));

		ReplyEntity replyEntity = ReplyEntity.builder()
				.member(memberEntity)
				.board(boardEntity)
				.contents(request.getContents())
				.build();

		replyRepository.save(replyEntity);
	}
}
