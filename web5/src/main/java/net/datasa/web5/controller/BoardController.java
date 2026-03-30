package net.datasa.web5.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.domain.dto.BoardWriteRequest;
import net.datasa.web5.security.AuthenticatedUser;
import net.datasa.web5.service.BoardService;
import net.datasa.web5.service.ReplyService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@Slf4j
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

	private final BoardService boardService;
	private final ReplyService replyService;

	@GetMapping("/new/test")
	public String test(@AuthenticationPrincipal AuthenticatedUser user) {
		log.debug("게시글 생성 테스트용 메서드 실행");
		boardService.test(user.getId());
		return "redirect:/";
	}

	@GetMapping("/list")
	public String list(Model model) {
		log.debug("게시글 전체 불러오기 메서드 실행");
		model.addAttribute("list", boardService.getListAll());
		return "/board/list";
	}

	@GetMapping("/write")
	public String write(Model model) {
		model.addAttribute("request", new BoardWriteRequest());
		return "/board/writeForm";
	}

	@PostMapping("/write")
	public String write(@AuthenticationPrincipal AuthenticatedUser user
			, @ModelAttribute BoardWriteRequest request
			, MultipartFile upload
	) throws IOException {
		log.debug("저장하기 위해 받은 값 {}", request);
		//----------------첨부파일 추가로 추가되는 코드----------------
		if (upload != null) {
			log.debug("업로드된 첨부파일 {}", upload);
			log.debug("Empty {}", upload.isEmpty());
			log.debug("파일명 {}", upload.getOriginalFilename());
			log.debug("파일종류 {}", upload.getContentType());
			log.debug("파라미터이름 {}", upload.getName());
			log.debug("파일크기 {}", upload.getSize());
			boardService.writeWithFile(request, user.getId(), upload);
		} else {
			//---------------------------------------------------------
			boardService.write(request, user.getId());
		}

		return "redirect:/board/list";
	}

	@GetMapping("/detail/{boardNum}")
	public String detail(@PathVariable("boardNum") int boardNum, Model model) {
		log.debug("상세보기 하려는 r글번호 {} ", boardNum);
		model.addAttribute("board", boardService.getDetail(boardNum));
		/* 댓글 기능으로 추가되는 코드 */
		model.addAttribute("replyList", replyService.getRepliesByBoardNum(boardNum));
		/*--------------------------*/
		return "/board/detailView";
	}
}
