package net.datasa.web6.controller.api;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web6.domain.dto.CommentDTO;
import net.datasa.web6.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/api/comments")
@Slf4j
@RequiredArgsConstructor
public class CommentRestController {

	private final CommentService service;

	@GetMapping
	public List<CommentDTO> getList(){
		log.debug("목록반환");
		return service.getList();
	}
	@PostMapping
	public void create(@RequestBody CommentDTO dto){
		log.debug("저장할 댓글 정보:{}",dto);
		service.create(dto);
	}
	@DeleteMapping("{num}")
	public void delete(@PathVariable("num") Integer num){
		log.debug("특정 댓글 삭제");
		service.delete(num);
	}
	@PatchMapping("{num}")
	public void update(@PathVariable("num") Integer num, @RequestBody CommentDTO dto){
		log.debug("특정 댓글 수정 {}", dto);
		dto.setNum(num);	// URI 기준으로 수정대상을 강제
		service.update(dto);
	}
}
