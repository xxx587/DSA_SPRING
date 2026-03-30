package net.datasa.web2.Controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// 어노테이션 : 이름표
// , 클래스에 붙여놓으면 스프링이 이 객체를 인식하게 됨
// , 객체의 생성과 소멸을 프레임워크에 맡김
@Slf4j
@Controller
public class HomeController {

	@GetMapping({"","/","/home"})
	public String home(){

		log.debug("home() 메서드 실행함");
		return "home";
	}

	// 랜덤으로 1~17까지의 숫자를 뽑는 기능을 가진 뷰를 반환 할꺼임
	@GetMapping("/random")
	public String random(){
		return "random17";
	}

}
