package net.datasa.web4.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web4.domain.dto.GuestbookInsertRequest;
import net.datasa.web4.domain.dto.GuestbookListResponse;
import net.datasa.web4.domain.dto.GuestbookUpdateRequest;
import net.datasa.web4.domain.entity.GuestbookEntity;
import net.datasa.web4.service.GuestbookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@Slf4j
@RequiredArgsConstructor
public class GuestbookController {
	
	private final GuestbookService service;
	
	@GetMapping("/test")
	public String test() {
		service.test();
		log.debug("test() 실행");
		return "redirect:/";
	}
	
	/**
	 * 글쓰기 화면으로 이동
	 *
	 * @return form.html
	 *
	 */
	@GetMapping("/write")
	public String write(Model model) {
		log.debug("write() 실행");
		model.addAttribute("dto", GuestbookListResponse.builder().build());
		return "form";
	}
	
	/**
	 * 글쓰기 화면에서 받은 값 처리 하기
	 *
	 */
	@PostMapping("/write")
	public String write(@ModelAttribute GuestbookInsertRequest dto) {
		log.debug(String.valueOf(dto));
		service.insert(dto);
		log.debug("write() 실행완료");
		return "redirect:/";
	}
	
	@GetMapping("/list")
	public String list(Model model) {
		List<GuestbookListResponse> dtoList = service.getList();
		log.debug("list() 실행");
		log.debug("response list {}", dtoList.size());
		log.debug("{}", dtoList);
		model.addAttribute("list", dtoList);
		return "list";
	}
	
	/**
	 * 삭제 요청 처리
	 *
	 */
	@PostMapping("/delete")
	public String delete(
			@RequestParam("num") Integer num,
			@RequestParam("password") String password,
			RedirectAttributes redirectAttributes //리다이렉트 직후 단 한번 세션을 잠깐 이용해 모델로 자동 바인딩 되는 임시 데이터(일회성 세션) 현재 요청 흐름 안에서 단 한번만 피드백을 띄우고 싶을 때 사용
	) {
		try {
			service.delete(num, password);
		} catch (Exception e) {
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("msg", e.getMessage());
		}
		log.debug("entity 삭제완료");
		return "redirect:/list";
	}
	
	@GetMapping("/update/{num}")
	public String update(@PathVariable("num") Integer num, Model model) {
		log.debug("수정할 아이디: {}", num);
		GuestbookListResponse response = service.select(num);
		model.addAttribute("dto", response);
		return "form";
	}
	
	/**
	 * 수정할 값 받아와서 수정완료 해주기
	 *
	 */
	@PostMapping("/update")
	public String update(
			@ModelAttribute GuestbookUpdateRequest request,
			RedirectAttributes redirectAttributes
	) {
		log.debug("폼을 통해 받은 수정된 값 확인하기: {}", request);
		try {
			service.update(request);
		} catch (RuntimeException e) {
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("msg", e.getMessage());
		}
		return "redirect:/";
	}
	
	
}
