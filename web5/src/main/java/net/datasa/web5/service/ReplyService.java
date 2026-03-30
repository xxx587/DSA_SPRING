package net.datasa.web5.service;

import net.datasa.web5.domain.dto.ReplyListResponse;
import net.datasa.web5.domain.dto.ReplyWriteRequest;

import java.util.List;

public interface ReplyService {

	/**
	 * 게시글 하나에 붙은 댓글들
	 * @param boardNum 댓글들을 불러오려고 하는 게시글 번호
	 * @return 특정 게시글에 달려있는 댓글들
	 */
	List<ReplyListResponse> getRepliesByBoardNum(int boardNum);

	/**
	 * 게시글 하나에 댓글 추가
	 * @param boardNum 댓글을 추가할 게시글
	 * @param request 댓글 추가 요청 객체
	 * @param memberId 댓글 작성자 아이디
	 */
	void write(int boardNum, ReplyWriteRequest request, String memberId);
}
