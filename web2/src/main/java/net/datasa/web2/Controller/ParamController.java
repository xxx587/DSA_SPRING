package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.domain.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Controller
@RequestMapping("/param")
public class ParamController {

	@GetMapping("/view1")
	public String view1() {
		return "paramView/view1";
	}

	@GetMapping("/view2")
	public String view2() {
		return "paramView/view2";
	}

	@GetMapping("/view3")
	public String view3() {
		return "paramView/view3";
	}

	//	@GetMapping("input1")
	@RequestMapping(value = "input1", method = RequestMethod.GET)
	public String input1(
			// view1.html이 수집해준 데이터(입력요소들의 name 속성값을 통해서 인식됨)를
			//   input1의 매개변수를 통해 받음
			// @RequestParam("[입력요소의 name 속성 속성값]") [타입] [매개변수이름]
			// @RequestParam("name = [입력요소의 name 속성 속성값]", defaultValue = "[기본값]") [타입] [매개변수이름]
			@RequestParam(name = "id", defaultValue = "aaa") String id,
			@RequestParam(name = "password") String password,
			@RequestParam("name") String namae
	) {
		log.debug("전달된 값> id: {}, password: {}, namae: {}", id, password, namae);
		log.debug("input1() 실행");
		return "redirect:/";
	}

	//	@PostMapping("input2")
	@RequestMapping(value = "input2", method = RequestMethod.POST)
	public String input2(
			@RequestParam(name = "id", defaultValue = "aaa") String id,
			@RequestParam(name = "password") String password,
			@RequestParam("name") String namae
	) {
		log.debug("전달된 값> id: {}, password: {}, namae: {}", id, password, namae);
		log.debug("input2() 실행");
		return "redirect:/";
	}

	@PostMapping("input3")
	public String input3(
			@ModelAttribute User user
	) {
		log.debug("전달된 값> User: {}", user);
		log.debug("input3() 실행");
		return "redirect:/";
	}

	@GetMapping("input4")
	public String input4(
			@RequestParam(name = "id", defaultValue = "bbb") String id,
			@RequestParam(name = "age", defaultValue = "111") String age
	){
		log.debug("input4()실행");
		log.debug("전달된 값> id: {} age: {}", id, age);
		return "redirect:/";
	}

	// PathVariable 방식
	@GetMapping("input5/{age}")
	public String input5(
			@PathVariable(name = "age") int age2
	){
		log.debug("input5()실행");
		log.debug("전달된 값> age: {}", age2);
		return "redirect:/";
	}

}
