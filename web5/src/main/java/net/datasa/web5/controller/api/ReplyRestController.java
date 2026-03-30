package net.datasa.web5.controller.api;

import net.datasa.web5.domain.dto.ReplyListResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/api/replies")
public class ReplyRestController {

	/**
	 * 모든 댓글 (미구현)
	 * GET /api/replies
	 * @return ReplyListResponseDTO의 리스트로 반환
	 */
	@GetMapping
	public List<ReplyListResponse> getReplies(){
		return List.of();
	}
}
