package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.domain.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j
@RequestMapping("/lom")
public class LomController {

	@GetMapping("/lombok")
	public String lombok(){
		log.debug("디버깅용 메세지 출력 : lombok() 실행");

		// @NoArgsConstructor 어노테이션을 통해 생성된 기본생성자 호출
		Person p = new Person();
		// @Setter로 생성된 셋터 사용
		p.setName("김연미");
		p.setAge(99);
		p.setGender("f");
		// @ToString 어노테이션을 통해 생성된 toString()이 자동호출됨
		log.debug("{}",p);
		log.debug("{}",p.getName()); // @Getter로 생성된 겟터 사용

		// @AllArgsConstructor 어노테이션을 통해 생성된 생성자 호출
		Person p2 = new Person("김형근", 99, "m");

		// 빌더 패턴을 이용해 생성한 객체
		Person p3 = Person.builder()
				.name("조태웅")
				.gender("m")
				.build();
		log.debug("{}",p3);
		return "redirect:/";		// 루트경로 재호출  http://localhost:9998/web2/ home()
	}
	@GetMapping("/logger")
	public String logger(){
		log.debug("디버깅용 메세지 출력 : logger() 실행");

		// @Slf4j 어노테이션이 있어야지만 쓸 수 있다
		// 로그 레벨별 출력 설정은 application.properties 에서 지정할 수 있다
		log.error("error 메세지 출력 : logger() 실행");
		log.warn("warn 메세지 출력 : logger() 실행");
		log.info("info 메세지 출력 : logger() 실행");
		log.debug("debug 메세지 출력 : logger() 실행");
		log.trace("trace 메세지 출력 : logger() 실행");
		return "redirect:/lom/lombok";	// http://localhost:9998/web2/lom/lombok 경로 재요청
	}
}
