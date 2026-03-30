package net.datasa.web3.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j
@RequestMapping("/storage")
public class StorageController {
	//브라우저 스토리지 사용해서 값을 저장하기
	@GetMapping("/save")
	public String save() {
		return "storage/save";
	}
	
	//브라우저 스토리지 사용해서 값을 저장한 값 읽기
	@GetMapping("/read")
	public String read() {
		return "storage/read";
	}
	//브라우저 스토리지 사용해서 값을 저장한 값 삭제
	@GetMapping("/delete")
	public String delete() {
		return "storage/delete";
	}
}
