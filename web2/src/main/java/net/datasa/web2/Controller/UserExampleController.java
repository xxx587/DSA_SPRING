package net.datasa.web2.Controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.domain.dto.ResidentRequest;
import net.datasa.web2.domain.dto.UserRegesterResponse;
import net.datasa.web2.domain.dto.UserRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;

@Slf4j
@Controller
@RequestMapping("/users")
public class UserExampleController {
	// 화면보여주기^^
	@GetMapping("/ssnFormV1")
	public String ssnv1() {
		return "userEx/ssnFormV1";
	}

	/**
	 * 입력한 이름과 주민번호를 각각 서버로 받음
	 * @return
	 */
	@PostMapping("/ssnFormV1")
	public String ssnv1Post(
			@RequestParam(name = "name") String name,
			@RequestParam(name = "ssn") String ssn
	) {
		log.debug("전달된 값:{}, {}", name, ssn);
		return "userEx/ssnFormV1";
	}

	// 화면보여주기^^
	@GetMapping("/ssnFormV2")
	public String ssnv2(Model model) {
		model.addAttribute("residentForm", new ResidentRequest());
		return "userEx/ssnFormV2";
	}

	/**
	 * 입력한 이름과 주민등록번호를 객체로 전달받아 처리
	 */
	@PostMapping("/ssnFormV2")
	public String ssnv2Post(
			@ModelAttribute("residentForm") @Valid ResidentRequest request
			, BindingResult bindingResult
			, Model model) {
		log.debug(String.valueOf(request));
		boolean error = false;

		if (bindingResult.hasErrors()) {
			log.debug(String.valueOf(bindingResult));
			error = true;
			model.addAttribute("error", error);
			return "userEx/ssnFormV2";
		}
		String ssn = request.getSsn();
		String gender = null;
		char ch;
		int y = 0, m = 0, d = 0, age = 0;

		// 현재연도
		Calendar c = Calendar.getInstance();
		int year = c.get(Calendar.YEAR);
		log.debug("현재연도:{}", year);


		// 성별
		ch = ssn.charAt(7); // 990101-1
		if (ch < '1' || ch > '4') {
			error = true;
		}
		try {
			gender = (ch == '1' || ch == '3') ? "남자" : "여자";

			// 생년월일
			y = Integer.parseInt(ssn.substring(0, 2));
			m = Integer.parseInt(ssn.substring(2, 4));
			d = Integer.parseInt(ssn.substring(4, 6));

			// 나이계산
			if (ch == '1' || ch == '2') {
				age = year - y - 1900;
			} else {
				age = year - y - 2000;
			}
		} catch (Exception e) {
			error = true;
		}

		if (error) {            // 처리에 문제가 발생한 경우 입력창으로 다시 보내기
			log.debug("에러 {}", error);
			model.addAttribute("error", error);
			return "userEx/ssnFormV2";
		}

		// 화면에 보여줄 데이터를 가공하는 로직
		model.addAttribute("name", request.getName());
		model.addAttribute("gender", gender);
		model.addAttribute("year", y);
		model.addAttribute("month", m);
		model.addAttribute("day", d);
		model.addAttribute("age", age);
		return "userEx/outputV2";
	}

	@GetMapping("/form")
	public String form(@ModelAttribute("user") UserRequest request) {
		return "userEx/userform";
	}

	// @Valid? DTO에 붙인 검증 규칙을 스프링이 자동 검사해 준다 / 컨트롤러가 받기 전에 필터링
	// BindingResult? 검증 실패시 자동예외 대신 BindingResult로 오류가 들어옴
	@PostMapping("/submit")
	public String submit(
			@ModelAttribute("user") @Valid UserRequest request
			, BindingResult bindingResult, Model model
	) {
		log.debug(String.valueOf(request));
		if (bindingResult.hasErrors()){
			System.out.println(bindingResult);
			bindingResult.getFieldErrors().forEach( error -> {
				System.out.println("-----------------");
				System.out.println("필드"+ error.getField());
				System.out.println("거부된 값"+ error.getRejectedValue());
				System.out.println("메세지"+ error.getDefaultMessage());
				System.out.println("-----------------");
			}  );
			return "userEx/userform";
		}

		// 정상처리
		request.getName();
		String[] splited = request.getEmail().split("@");
		UserRegesterResponse response = new UserRegesterResponse();
		response.setName(request.getName());
		response.setNickname(splited[0]);
		
		log.debug("검증에 성공하여 홈화면으로 리다이렉트 할게요^^");
		
		System.out.println(response.getName()+"("+response.getNickname()+")님 가입 감사합니다");
		model.addAttribute("response", response);
		
		return "userEx/outputView";

	}
}
