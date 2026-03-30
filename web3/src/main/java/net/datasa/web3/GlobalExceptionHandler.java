package net.datasa.web3;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// 모든 컨트롤러에서 발생하는 공통 기능을 한 곳에서 처리하는 전역 지원 컴포넌트로 지정
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	/*
	 *	전역 예외처리기의 목적
	 * 	- 컨트롤러단에서 중복되는 try-catch 제거
	 * 	- 예외 상황에 대한 일관된 응답 형식 제공
	 * 	- 공통 오류 화면/메세지/로그를 일원화 하여 관리
	 *
	 * 	주의
	 * 	서비스 내부의 비즈니스 로직을 대체하거나 숨기는데 사용하지 않기
	 * 	전역예외처리기는 표준적 오류 응답만을 담당하도록 하기
	 */
	
	/**
	 * 존재하지 않는 사용자를 조회한 경우 (의도적으로 던져진 예외를 주로 처리)
	 * @param ex 전달받은 예외
	 * @param model 화면에 표시할 메세지
	 * @return notFound.html 반환
	 */
	@ExceptionHandler(EntityNotFoundException.class)
	public String handleEntityNotFound(EntityNotFoundException ex, Model model){
		log.warn(ex.getMessage());
		model.addAttribute("message", ex.getMessage() );
		return "error/notfound";
	}
	
	/**
	 * 잘못된 파라미터 등 일반적 비즈니스 오류
	 * @param ex 전달받은 예외
	 * @param model 화면에 표시할 메세지
	 * @return badRequest.html 반환
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	public String handleIllegalArgument(IllegalArgumentException ex, Model model){
		log.warn("잘못된요청 : {}", ex.getMessage());
		model.addAttribute("message", ex.getMessage() );
		
		return "error/badrequest";
	}
	
	/**
	 * 예상하지 못한 모든 예외 처리
	 */
	@ExceptionHandler(Exception.class)
	public String handleException(Exception ex, Model model){
		log.error("시스템 오류 발생", ex);
		model.addAttribute("message", "시스템 오류가 발생했습니다 관리자에게 문의하세요");
		return "error/servererror";
	}
}
