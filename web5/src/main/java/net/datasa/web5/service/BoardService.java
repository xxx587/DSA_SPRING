package net.datasa.web5.service;

import net.datasa.web5.domain.dto.BoardDetailResponse;
import net.datasa.web5.domain.dto.BoardListResponse;
import net.datasa.web5.domain.dto.BoardUpdateRequest;
import net.datasa.web5.domain.dto.BoardWriteRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface BoardService {
	void test(String id);

	/**
	 * 게시글 전체조회
	 * @return 글목록
 	 */
	List<BoardListResponse> getListAll();

	/**
	 * 게시판 글 저장
	 * @param request 저장할 글 내용 객체
	 * @param memberId	게시글 작성자 ID
	 */
	void write(BoardWriteRequest request, String memberId);

	/**
	 * 게시글 하나 조회
	 * @param boardNum 게시글 번호
	 * @return	게시글 상세를 담은 객체
	 */
	BoardDetailResponse getDetail(int boardNum);

	/**
	 * 게시글 수정
	 * @param request 수정된 게시글 정보를 담은 객체 (게시글 번호 포함)
	 * @param memberId 수정동작의 주체 == 게시글 작성자 ID
	 */
	void update(BoardUpdateRequest request, String memberId);

	/**
	 * 게시글 삭제
	 * @param boardNum 삭제할 게시글 번호
	 * @param memberId 삭제동작의 주체 == 게시글 작성자 ID
	 */
	void delete(int boardNum, String memberId);

	void writeWithFile(BoardWriteRequest request, String id, MultipartFile upload) throws IOException;
}
