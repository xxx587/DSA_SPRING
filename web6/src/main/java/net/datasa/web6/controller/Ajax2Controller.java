package net.datasa.web6.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web6.domain.dto.PersonDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@Slf4j
public class Ajax2Controller {
	@GetMapping("ajax2")
	public String ajax2(){
		log.debug("ajax2화면 띄움");
		return "ajax2";
	}

	@PostMapping("insert1")
	@ResponseBody
	public void insert1(
			@RequestParam("name")  String name
			, @RequestParam("age") String age
			, @RequestParam("tel") String tel
	){
			log.debug("insert1() : name= {}, age={}, tel={}", name, age, tel);

	}

	@PostMapping("insert2")
	@ResponseBody
	public void insert2(
			@ModelAttribute PersonDTO person
	){
		log.debug("insert2() : person= {}", person);

	}

	/**
	 * FormData 전송 방식
	 */
	@PostMapping("insert3")
	@ResponseBody
	public void insert3(
			@ModelAttribute PersonDTO personDTO
	){
		log.debug("insert3() : person= {}", personDTO);
	}

	/**
	 * 임의의 DTO객체를 클라이언트로 반환
	 *
	 * - 반환값은 ResponseBody에 의해 자동으로 JSON 객체로 변환되어 전달함
	 */
	@ResponseBody
	@GetMapping("getObject")
	public PersonDTO getObject(){ return new PersonDTO("홍길동","20","121-121212"); }

	/**
	 * DTO 리스트를 클라이언트로 반환
	 *
	 * @return JSON 배열 형태로 응답
	 */
	@ResponseBody
	@GetMapping("getList")
	public ArrayList<PersonDTO> getList(){
		ArrayList<PersonDTO> personDTOS = new ArrayList<>();
		personDTOS.add(new PersonDTO("홍길동","20","121-121212"));
		personDTOS.add(new PersonDTO("강감찬","30","22-22"));
		personDTOS.add(new PersonDTO("이순신","40","33-33"));
		return personDTOS;
	}

	/**
	 * 자바스크립트 코드로 임의로 생성한 배열을 서버가 받아내기
	 * = 클라이언트로부터 문자열 배열을 받음
	 *
	 * - 동일한 파라미터 이름(ar)에 문자열을 담아 여러번 전달하면 spring에서 String[]으로 바인딩
	 */
	@PostMapping("sendArray")
	@ResponseBody
	public void sendArray(
			@RequestParam(name="ar") String[] ar
	){
		log.debug(Arrays.toString(ar));
		for (String s : ar){
			log.debug("배열 요소: {}", s);
		}
	}

	@PostMapping("sendObjectArr")
	@ResponseBody
	public void sendObjectArr(@RequestParam(name="ar") String ar) throws JsonProcessingException {
		log.debug("전달받은 JSON문자열{}", ar);

		// JSON 문자열 -> 객체리스트로 변환
		ObjectMapper mapper = new ObjectMapper();
		ArrayList<PersonDTO> list =
				mapper.readValue(ar, new TypeReference<>(){});
		log.debug("변환결과 :{}", list);

		for (PersonDTO dto : list){
			log.debug("요소 값 {}", dto);
			log.debug("이름 {}", dto.getName());
		}
	}

	@PostMapping("sendJsonArr")
	@ResponseBody
	public void sendJsonArr(@RequestBody List<PersonDTO> list){
		log.debug("전달받은 객체 리스트{}", list);

		for (PersonDTO dto : list){
			log.debug("요소{}", dto);
		}
	}
	// 같은 데이터지만 전송위치(parameter vs body)와 바인딩 방식(ModelAttribute/RequestParam vs RequestBody)이 다르다
}
