package net.datasa.web3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@Slf4j
@RequestMapping("/ck")
public class CookieController {
	// 쿠키 저장
	@GetMapping("/cookie1")
	public String cookie1(HttpServletResponse response) {
		// HttpServletResponse : 서버-> 클라이언트로 돌려보낼 응답을 조작하는 객체
		String str = "strabcd";    // 쿠키에 들어갈 value 에는 공백을 넣지 않도록 한다.
		// 쿠키 생성
		Cookie c1 = new Cookie("str", str);
		
		// 쿠키의 종료 시점 :
		// 지정하지 않으면 세션쿠키(브라우저 종료시 삭제되는 쿠키)가 됨
		// -1로 지정하면 세션쿠키(브라우저 종료시 삭제되는 쿠키)가 됨
		// 0으로 지정하면? 쿠키를 삭제하게 됨
		c1.setMaxAge(60 * 60 * 24 * 3);    // 초 단위 인자 전달
		
		// 쿠키의 경로 :
		// 사이트 내 특정 경로에서 쿠키를 사용하도록 설정하는 것
		// 기본값은 해당 쿠키를 만든 URL 경로
		c1.setPath("/");
		// 쿠키를 http 요청에 대한 응답에 담아서 클라이언트로 보내면 클라이언트측 브라우저에 저장됨
		response.addCookie(c1);
		
		// insertForm 화면에서 사용할 쿠키를 생성해보기
		Cookie c2 = new Cookie("insert", "/web3/insertForm에서사용하려고만듬");
		c2.setPath("/web3/insertForm");
		response.addCookie(c2);
		
		// 루트경로 쿠키 하나 더 만듬
		Cookie c3 = new Cookie("cookie", "cookie");
		c3.setPath("/");
		c3.setMaxAge(60 * 60);
		response.addCookie(c3);
		
		log.debug("쿠키저장");
		return "redirect:/";
	}
	
	// 쿠키 삭제
	@GetMapping("/cookie2")
	public String cookie2(HttpServletResponse response) {
		// 같은 이름을 가진 쿠키를 생성
		Cookie c1 = new Cookie("str", null);
		c1.setMaxAge(0);
		c1.setPath("/");
		response.addCookie(c1);
		
		Cookie cookie3 = new Cookie("cookie", null);    // 단순히 null 값을 지정하는것으로 쿠키가 삭제되지 않는다
		cookie3.setPath("/");        // 쿠키를 삭제하려면 쿠키를 생성했던 경로를 지정해서 잘 덮어씌워야 함
		cookie3.setMaxAge(0);        // key value 쌍 자체가 삭제되려면 종료시점을 재설정 해야 함
		response.addCookie(cookie3);
		log.debug("쿠키 삭제");
		return "redirect:/";
	}
	
	// 쿠키 읽기
	@GetMapping("/cookie3")
	public String cookie3(
			// 쿠키값을 컨트롤러측 메서드의 파라미터로 바인딩
			@CookieValue(name = "str", defaultValue = "없음") String str,
			@CookieValue(name = "cookie") String cookie
	) {
		log.debug("쿠키 읽기");
		log.debug("쿠키값1: {}", str);
		log.debug("쿠키값2: {}", cookie);
		return "redirect:/";
	}
	
	/**
	 * 방문횟수 카운트
	 * 이름과 방문횟수가 저장된 쿠키를 읽어온다
	 * 저장된 이름이 없으면 입력하는 페이지로 이동하여 입력을 받기
	 *
	 */
	@GetMapping("/count")
	public String count(HttpServletResponse response,
						@CookieValue(name = "count", defaultValue = "0") int count,
						@CookieValue(name = "name", defaultValue = "") String name,
						Model model
	) {
		if (name == null || name.isEmpty()) {
			return "redirect:/ck/inputname";
		}
		
		count++;
		Cookie countCookie = new Cookie("count", Integer.toString(count));
		countCookie.setMaxAge(60 * 60);
		countCookie.setPath("/");
		response.addCookie(countCookie);
		model.addAttribute("name", name);
		model.addAttribute("count", count);
		
		return "count";
	}
	
	@GetMapping("/inputname")
	public String inputname() {
		return "/inputname";
	}
	
	@PostMapping("/inputname")
	public String inputname(@RequestParam("name") String name, HttpServletResponse response) {
		//입력란을 통해 받은 값을 쿠키에 심기
		Cookie nameCookie = new Cookie("name", name);
		nameCookie.setMaxAge(60 * 60);
		nameCookie.setPath("/");
		response.addCookie(nameCookie);
		//새 유저정보가 들어왔으므로 방문횟수 카운트 초기화 시킴
		Cookie count = new Cookie("count", Integer.toString(0));
		count.setMaxAge(60 * 60);
		count.setPath("/");
		response.addCookie(count);
		
		return "redirect:/ck/count";
	}
	
}