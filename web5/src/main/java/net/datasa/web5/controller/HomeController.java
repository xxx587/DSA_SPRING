package net.datasa.web5.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.security.AuthenticatedUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
public class HomeController {

	@GetMapping("/")
	public String home(){
		log.debug("게시판^^ home()");
		return "home";
	}

	/**
	 * 로그인 되어있는지 확인하기 위한 테스트용 경로
	 * @return
	 */
	@GetMapping("/test/auth")
	@ResponseBody
	public String authTest(@AuthenticationPrincipal AuthenticatedUser user){
		return user == null ?  "로그인 안된거임!" : user.getName()+"님 로그인 된 상태임!!"  ;
	}
}
