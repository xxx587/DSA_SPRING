package net.datasa.web5.controller.api;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.domain.dto.BoardDetailResponse;
import net.datasa.web5.domain.dto.BoardWriteRequest;
import net.datasa.web5.domain.dto.ReplyWriteRequest;
import net.datasa.web5.security.AuthenticatedUser;
import net.datasa.web5.service.BoardService;
import net.datasa.web5.service.ReplyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardRestController {

	private final BoardService boardService;
	private final ReplyService replyService;

	/**
	 * 특정 게시글 정보
	 * GET /api/boards/{id}
	 */
	@GetMapping("{id}")
	public BoardDetailResponse getBoard(@PathVariable int id) {
		return boardService.getDetail(id);
	}

	/**
	 * 특정 게시글 삭제
	 * DELETE /api/boards/{id}
	 */
	@DeleteMapping("{id}")
	public void delete(@PathVariable int id
			, @AuthenticationPrincipal AuthenticatedUser user) {
		boardService.delete(id, user.getId());
	}

	/**
	 * 게시글 생성
	 */
	@PostMapping
	public ResponseEntity<Void> createBoard(
			@AuthenticationPrincipal AuthenticatedUser user
			, @RequestBody BoardWriteRequest request
	){
		boardService.write(request, user.getId());
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@PostMapping("{boardNum}/replies")
	public ResponseEntity<Void> createReply(
			@AuthenticationPrincipal AuthenticatedUser user
			,@PathVariable(name = "boardNum") int boardNum
			, @RequestBody ReplyWriteRequest request
	){
		log.debug("댓글을 추가하려는 게시글의 번호 {}", boardNum);
		log.debug("추가하려는 댓글 내용 {}", request);
		replyService.write(boardNum, request, user.getId());
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}


}
