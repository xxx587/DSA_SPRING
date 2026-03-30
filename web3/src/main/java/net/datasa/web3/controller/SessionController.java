package net.datasa.web3.controller;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@Controller
@RequestMapping("/ss")
//@RequiredArgsConstructor
public class SessionController {

//	private final PersonService service;
	
	//세션에 값 저장
	@GetMapping("/session1")
	public String session1(HttpSession session) {
		log.debug("session1() 실행");
		session.setAttribute("name", "홍길동");
		return "redirect:/";
	}
	
	//세션 읽기
	@GetMapping("/session2")
	public String session2(HttpSession session) {
		log.debug("session2() 실행");
//		session.getAttribute("name"); 읽어오는 부분
		log.debug("세션 읽기: {}", session.getAttribute("name"));
		return "redirect:/";
	}
	
	//세션 값 삭제
	@GetMapping("/session3")
	public String session3(HttpSession session) {
		log.debug("session3() 실행 전");
		session.removeAttribute("name");
		log.debug("session3() 실행 후");
		return "redirect:/";
	}
	
	//로그인 폼
	@GetMapping("/login")
	public String login() {
		return "user/login";
	}
	
	//로그인 처리
	@PostMapping("/login")
	public String login(
			@RequestParam("id") String id,
			@RequestParam("pw") String password,
			HttpSession session
			) {
		log.debug("로그인 시도 처리 id: {}", id);
		log.debug("로그인 시도 처리 pw: {}", password);
		
		
//		//DB로 로그인하기
//		PersonResponse person = service.select(id);
//
//		if (password.equals(person.getName())) {
//			//로그인 상태 저장해주기
//			session.setAttribute("loginId", id);
//			log.debug("로그인 처리 됨 >> {}", session.getAttribute("loginId"));
//			return "redirect:/";
//		} else {
//			//로그인 실패이므로 아무것도 안하고 로그인 폼으로 돌려보내기
//			return "user/login";
//		}
//
//	}
	
	
	
	//id가 abc, pw가 123인 경우에만 로그인 된 것으로 처리
		if (id.equals("abc") && password.equals("123")) {
			//로그인 상태 저장해주기
			session.setAttribute("loginId", id);
			log.debug("로그인 처리 됨 >> {}", session.getAttribute("loginId"));
			return "redirect:/";
		} else {
			//로그인 실패이므로 아무것도 안하고 로그인 폼으로 돌려보내기
			return "user/login";
		}

	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		//removeAttribute: 세션을 유지한 채 특정 값만 정리
		session.removeAttribute("loginId");
		//invalidate: 세션 전체를 종료(파기) >> 로그아웃의 경우 invalidate쪽이 더 좋음
		session.invalidate();
		return "redirect:/";
	}
	
}
