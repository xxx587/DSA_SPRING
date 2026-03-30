package net.datasa.web3.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web3.domain.dto.PersonRequest;
import net.datasa.web3.domain.dto.PersonResponse;
import net.datasa.web3.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@Slf4j
@RequiredArgsConstructor // private final PersonService personService >> 이 부분을 자동으로 주입받음
public class PersonController {
	
	
	private final PersonService personService;
	
	/**
	 *
	 * */
	
	@GetMapping("/test")
	public String test() {
		log.debug("test() 실행");
		// 데이터를 생성하고 db로 집어넣는 (동작을 하는 코드 = 메서드)
		
		//객체인스턴스.메서드이름();
		personService.test();
		return "redirect:/";
	}
	
	/**
	 * 입력 폼으로 이동하기
	 * @return 사용자 입력 폼 html
	 * */
	@GetMapping("/insertform")
	public String insert(Model model) {
		model.addAttribute("dto", new PersonRequest());
		return "person/insertform";
	}
	
	@PostMapping("/insert")
	public String insert2(@ModelAttribute(name = "dto") PersonRequest dto) {
		log.debug("폼데이터로 전달 받은거{}", dto);
		personService.insert(dto);
		return "redirect:/";
	}
	
	@GetMapping("/selectform")
	public String select() {
		return "person/selectform";
	}
	
	
	/**
	 * 펌에서 입력받은 아이디를 전달
	 * @param id 조회할 아이디
	 * @return 결과창 화면 html
	 * */
	@GetMapping("/select")
	public String select2(@RequestParam("id") String id, Model model) {
		log.debug("조회할 이이디 {}", id);
		PersonResponse response = personService.select(id);
		log.debug("조회 결과 화면에 뿌려줄 내용 {}", response);
		model.addAttribute("response", response);
		model.addAttribute("id", id);
		
		return "person/selectoutput";
	}
	
	@GetMapping("/selectall")
	public String select(Model model) {
		log.debug("전체목록 조회 실행");
		List<PersonResponse> people = personService.selectAll();
		model.addAttribute("str", "보여주고 싶은 문자열");
		model.addAttribute("people", people);
		return "person/peoplelist";
	}
	
	@GetMapping("/deleteForm")
	public String delete() {
		return "person/deleteform";
	}
	
	/**
	 * 폼에서 삭제할 아이디를 받아옴
	 * @param id 삭제할 아이디
	 * @param model 뷰에 넘겨줄 결과를 담는 객체
	 * @return 삭제 결과 뷰
	 */
	@PostMapping("/delete")
	public String delete(@RequestParam("id") String id, Model model) {
		log.debug("삭제할 아이디 {}", id);
		boolean result = false;
		// 삭제 동작을 서비스에 위임
		result = personService.delete(id);
//		try {
//		} catch (RuntimeException e) {
//			return "error/notFound";
//		}
		
		model.addAttribute("id", id);
		model.addAttribute("result", result);
		return "person/deleteresult";
	}
	
	/**
	 * 1명의 회원정보를 수정하기 위한 수정폼으로 이동
	 * PathVariable 방식
	 */
	@GetMapping("/update/{id}")
	public String updateForm(@PathVariable("id") String id, Model model) {
		log.debug("수정할 아이디:{}, ", id);
		
		PersonResponse person = personService.select(id);
		model.addAttribute("dto", person);
		return "person/updateform";
	}
	
	/**
	 * 사용자가 폼에 입력한 데이터를 전달받아 서비스 호출해서 정보 업데이트 처리
	 * @param dto 사용자 입력 폼을 통해 전달 받은 dto 객체
	 * @return 수정된 아이디의 상세보기로 이동
	 */
	@PostMapping("/update")
	public String update(@ModelAttribute(name = "dto") PersonRequest dto) throws Exception {
		log.debug("전달된 데이터: {}", dto);
		
		// 데이터 가지고 수정처리 하기
		personService.update(dto);
		
		return "redirect:/select?id=" + dto.getId();
	}
	
	
}
