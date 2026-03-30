package net.datasa.web3.controller;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@Controller
public class HomeController {
	
	@GetMapping("/")
	public String home(HttpSession session, Model model,
					   @CookieValue(name = "name") String name,
					   @CookieValue(name = "count") int count) {
		log.debug("home() 실행");
		model.addAttribute("loginId", session.getAttribute("loginId"));
		model.addAttribute("name", name);
		model.addAttribute("count", count);
		return "home";
	}
	
	//세션 읽어서 할 때에는 Model 사용 안해도 됨
//	@GetMapping("/")
//	public String home() {
//		log.debug("home() 실행");
//		return "home";
//	}
}
