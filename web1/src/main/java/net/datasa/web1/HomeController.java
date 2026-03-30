package net.datasa.web1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
		// http://localhost:8888/web1/home 경로로 요청이 들어왔을 때 실행 될 메서드
		@GetMapping("home")
				public String home() {
			System.out.println("home() 실행");
			
			//templates 경로의 home.html
			return "home";
		}
	
	@GetMapping("cssfiletestview")
	public String cssfiletestview() {
		System.out.println("cssfiletestview() 실행");
		
		return "cssfiletestview";
	}
	
	@GetMapping("imgtest")
	public String imgtest() {
		System.out.println("imgtest() 실행");
		
		return "imgtest";
	}
	
	//GetMapping은 주소 연관, return은 html파일 이름
	@GetMapping("jstest")
	public String jstest() {
		System.out.println("jstest() 실행");
		
		return "jstest";
	}
}
