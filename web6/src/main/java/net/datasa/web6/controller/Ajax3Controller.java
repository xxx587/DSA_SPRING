package net.datasa.web6.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web6.service.AjaxService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
//@ResponseBody
@Slf4j
@RequiredArgsConstructor
public class Ajax3Controller {

	private final AjaxService ajaxService;
	/**
	 * 추천 페이지로 이동
	 */
	@GetMapping("like")
	public String like() {
		return "like";
	}

	/**
	 * 글 하나 추천 처리
	 * @param boardNum 추천할 글 번호
	 * @return 증가 된 추천 수
	 */
	@PostMapping("like")
	@ResponseBody	// fetch 요청에 대한 처리를 할때 꼭 까먹지 말자 ㅠㅠ
	public int like(
			@RequestParam("boardNum") int boardNum
	) {
		log.debug("추천수 증가시키려는 글 번호 {}",boardNum);
		return ajaxService.likeUp(boardNum);
	}

	/**
	 * 아이디 중복확인 기능 예제 페이지로 이동^^
	 * @return HTML파일명
	 */
	@GetMapping("idDuplicate")
	public String idDuplicate(){ return "idDuplicate"; }

	@PostMapping("idDuplicate")
	@ResponseBody	// 값을 반환하고 싶을때 까먹지 말기 ㅠㅠ 근데 클래스에 부여해도 됨 하지만 그 클래스에선 뷰 반환 못 하겠지 ㄷㄷ
	public Boolean idDuplicate(@RequestParam("id") String id){
		log.debug("중복 확인 할 아이디 {}", id);
		// 서비스의 메서드를 통해 id 중복확인 하기
		boolean result = ajaxService.isDuplicate(id);
		return result;
	}
}
