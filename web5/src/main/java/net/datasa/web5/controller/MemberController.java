package net.datasa.web5.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.domain.dto.JoinRequest;
import net.datasa.web5.domain.dto.MemberDetailResponse;
import net.datasa.web5.domain.dto.MemberInfoResponse;
import net.datasa.web5.security.AuthenticatedUser;
import net.datasa.web5.service.MemberService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@Slf4j
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {

	private final MemberService memberService;

	@GetMapping("/test")
	public String test(){
		log.debug("임의 회원 레코드 추가 test 실행");
		memberService.test();
		return "redirect:/";
	}
	@GetMapping("/join")
	public String join(){
		return "/member/join";
	}
	@PostMapping("/join")
	public String join(@ModelAttribute JoinRequest dto) {
		log.debug("전달된 가입 정보 {}", dto);
		memberService.join(dto);
		return "redirect:/";
	}

	/**
	 * 중복 확인할 아이디를 입력받을 창을 보여줌
	 * @return 중보확인 창
	 */
	@GetMapping("/idCheckForm")
	public String idCheck(){
		return "/member/idCheckWin";
	}

	/**
	 * 입력받은 아이디로 조회 요청 처리
	 * @param searchId 입력받은 아이디
	 * @return
	 */
	@GetMapping("/idCheck")
	public String idCheck(
			@RequestParam("searchId") String searchId
			, Model model
	){
		log.debug("검색 할 id {}", searchId);
		boolean result = memberService.isValid(searchId);
		log.debug("사용해도 되는지 여부 {}", result);

		model.addAttribute("searchId", searchId);
		model.addAttribute("result", result);
		return "/member/idCheckWin";
	}
//
//	@GetMapping("/list")
//	public String list(Model model){
//		List<MemberInfoResponse> list = memberService.getList();
//
//		model.addAttribute("list", list);
//		return "/member/list";
//	}

	@GetMapping("/list")
	public String list(
			@RequestParam(value = "sort", defaultValue = "memberId") String sort
			, @RequestParam(value = "direction", defaultValue = "asc") String direction
			, Model model){
		List<MemberInfoResponse> list = memberService.getList(sort, direction);

		model.addAttribute("list", list);
		return "/member/list";
	}
	@GetMapping("/login")
	public String login(){
		return "member/loginForm";
	}

	/**
	 * 특정 멤버 정보 읽어서 화면에 보여주기 => 회원 정보 상세보기
	 */
	@GetMapping("/detail/{id}")
	public String detail(@PathVariable String id, Model model){
		log.debug("상세를 확인할 유저 id {}", id);
		MemberDetailResponse response = memberService.getMemberDetailById(id);
		log.debug("반환받은 회원 상세 dto 객체 {}", response);
		model.addAttribute("memberDetail",response);
		return "/member/detailView";
	}

	@GetMapping("/mypage")
	public String mypage(@AuthenticationPrincipal AuthenticatedUser user){
		log.debug("현재 로그인 중인 유저 정보 {}", user);
		return "redirect:/member/detail/"+user.getId();
	}
}
