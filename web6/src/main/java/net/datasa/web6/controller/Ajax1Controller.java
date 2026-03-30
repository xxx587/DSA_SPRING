package net.datasa.web6.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
public class Ajax1Controller {
	/**
	 * 테스트 페이지 1로 이동
	 */
	@GetMapping("ajax1")
	public String ajax1() {
		return "ajax1";
	}

	/**
	 * ajax 요청에 대한 응답
	 * @return
	 */
	@GetMapping("ajaxtest1")
	@ResponseBody
	public String ajaxtest1() {
		log.debug("자바스크립트측 test1()함수를 실행하면서 fetch 요청이 들어와서 처리");
		// 반환값과 상태코드를 지정하지 않으면 SpringMVC 기본규칙에 따라 200OK로 처리
		throw new RuntimeException("강제로 발생시킨 예외");
		// 예외 발생한 경우는 기본규칙에 따라 500
//		return "fetch요청의 결과";
	}

	/**
	 * ajax 요청 (POST 방식)에 대한 응답
	 */
	@PostMapping("ajaxtest2")
	@ResponseBody
	public String ajaxtest2(@RequestParam(name = "str") String str){
		log.debug("ajaxtest2에서 출력:{}", str);
		return "ajaxtest2메서드가 만들어서 보낸 문자열";
	}
	/**
	 * 숫자값 두개를 담은 요청
	 */
	@PostMapping("ajaxtest3")
	@ResponseBody
	public int ajaxtest3(
			@RequestParam(name = "num1") int num1
			,@RequestParam(name = "num2") int num2
	){
		log.debug("ajaxtest3에서 출력:{}, {}", num1, num2);

		return num1 + num2;
	}

	@PostMapping("ajaxtest4")
	@ResponseBody
	public ResponseEntity<?> ajaxtest4(
			@RequestParam(name = "num3") String num3
			,@RequestParam(name = "num4") String num4
	){
		log.debug("ajaxtest4에서 출력:{}, {}", num3, num4);

		try{
			int a = Integer.parseInt(num3);        // 정수로 변환할 수 없음
			int b = Integer.parseInt(num4);

			int result = a / b;			// 0으로 나눌 수 없음

			return ResponseEntity.ok(result);		// 200
		} catch (NumberFormatException e) {		// 400
			e.printStackTrace();
			return ResponseEntity.badRequest().body("정수가 아닙니다");
		} catch (ArithmeticException e) {    // 400
			e.printStackTrace();
			return ResponseEntity.badRequest().body("0으로 나눌 수 없습니다");
		}


	}
}
