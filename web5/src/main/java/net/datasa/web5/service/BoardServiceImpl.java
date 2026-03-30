package net.datasa.web5.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.domain.dto.BoardDetailResponse;
import net.datasa.web5.domain.dto.BoardListResponse;
import net.datasa.web5.domain.dto.BoardUpdateRequest;
import net.datasa.web5.domain.dto.BoardWriteRequest;
import net.datasa.web5.domain.entity.BoardEntity;
import net.datasa.web5.domain.entity.MemberEntity;
import net.datasa.web5.repository.BoardRepository;
import net.datasa.web5.repository.MemberRepository;
import net.datasa.web5.util.FileManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

	private final MemberRepository memberRepository;
	private final BoardRepository boardRepository;
	private final FileManager fileManager;


	/**
	 * 임의의 게시글 엔티티를 생성하여 저장하기
	 * @param memberId 게시글 주인(회원) memberId
	 */
	@Override
	public void test(String memberId) {
		MemberEntity memberEntity = memberRepository.findById(memberId)
				.orElseThrow(() -> new EntityNotFoundException(memberId + "회원이 존재하지 않습니다."));
		BoardEntity boardEntity = BoardEntity.builder()
				.title("임의로 생성한 게시글")
				.contents("임의로 생성한 게시글의 내용을 작성 했습니다요^^")
				.member(memberEntity)
				.viewCount(0)
				.likeCount(0)
				.build();
		boardRepository.save(boardEntity);
	}

	/**
	 * 게시글 전체조회
	 *
	 * @return 글목록
	 */
	@Override
	public List<BoardListResponse> getListAll() {
		return boardRepository.findAll().stream()
				.map(BoardListResponse::fromEntity)
				.toList();
	}

	/**
	 * 게시판 글 저장
	 *
	 * @param request  저장할 글 내용 객체
	 * @param memberId 게시글 작성자 ID
	 */
	@Override
	public void write(BoardWriteRequest request, String memberId) {
		MemberEntity member = memberRepository.findById(memberId).orElseThrow(() -> new EntityNotFoundException(memberId + "는 존재하지 않는 회원입니다"));
		BoardEntity board = BoardEntity.builder()
				.title(request.getTitle())
				.contents(request.getContents())
				.member(member)
				.viewCount(0)
				.likeCount(0)
				.build();
		boardRepository.save(board);
	}

	/**
	 * 게시글 하나 조회
	 *
	 * @param boardNum 게시글 번호
	 * @return 게시글 상세를 담은 객체
	 */
	@Override
	public BoardDetailResponse getDetail(int boardNum) {
		BoardEntity entity = boardRepository.findById(boardNum).orElseThrow(() -> new EntityNotFoundException("존재하지 않는 게시글 입니다^^"));

		return BoardDetailResponse.builder()
				.boardNum(entity.getBoardNum())
				.title(entity.getTitle())
				.contents(entity.getContents())
				.viewCount(entity.getViewCount())
				.likeCount(entity.getLikeCount())
				.memberId(entity.getMember().getMemberId())
				.memberName(entity.getMember().getMemberId())
				.createDate(entity.getCreateDate())
				.updateDate(entity.getUpdateDate())
				.build();
	}

	/**
	 * 게시글 수정
	 *
	 * @param request  수정된 게시글 정보를 담은 객체 (게시글 번호 포함)
	 * @param memberId 수정동작의 주체 == 게시글 작성자 ID
	 */
	@Override
	public void update(BoardUpdateRequest request, String memberId) {

	}

	/**
	 * 게시글 삭제
	 *
	 * @param boardNum 삭제할 게시글 번호
	 * @param memberId 삭제동작의 주체 == 게시글 작성자 ID
	 */
	@Override
	public void delete(int boardNum, String memberId) {

	}

	@Override
	public void writeWithFile(BoardWriteRequest request, String id, MultipartFile upload) throws IOException {
		MemberEntity member = memberRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(id + "는 존재하지 않는 회원입니다"));
		BoardEntity board = BoardEntity.builder()
				.title(request.getTitle())
				.contents(request.getContents())
				.member(member)
				.viewCount(0)
				.likeCount(0)
				.build();
		//-----------첨부파일로 인해 추가되는 코드--------------
		if (upload != null && !upload.isEmpty()) {
			// 서버측 컴퓨터의 특정 위치(board.uploadPath)에 업로드된 파일(upload)을 복사하여 저장한다...
			fileManager.saveFile(upload);
		}
		//--------------------------------------------------
		boardRepository.save(board);
	}

}
