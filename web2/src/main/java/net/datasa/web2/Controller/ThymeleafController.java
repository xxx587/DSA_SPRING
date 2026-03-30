package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.domain.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RequestMapping("/th")        // 현재 클래스의 모든 메서드 공통경로
@Controller
public class ThymeleafController {

	@GetMapping("/modelview")
	public String modelview(Model model) {
		String str = "서버에서만들어낸 문자열";
		int num = 100;
		Person person = new Person("박수용", 44, "male");

//		model.addAttribute( "string", str);
//		model.addAttribute( "num", num);
//		model.addAttribute( "person", person);

		model.addAllAttributes(Map.of(
				"string", str,
				"num", num,
				"person", person
		));
		return "thview/modelview";
	}

	@GetMapping("thymeleaf1")
	public String thymeleaf1(Model model) {
		String str = "문자열";
		int num = 300;
		Person p = new Person("이상학", 19, "male");
		String tag = "<marquee>신기한 태그 ㅎㅎ</marquee>";
		String url = "https://google.com";

		model.addAttribute("str", str);
		model.addAttribute("num", num);
		model.addAttribute("p", p);
		model.addAttribute("tag", tag);
		model.addAttribute("url", url);

		model.addAttribute("paramView3", "/param/view3");

		model.addAttribute("person"
				, new Person("김형근", 66, null));
		return "thview/thymeleaf1";
	}

	@GetMapping("thymeleaf2")
	public String thymeleaf2(Model model) {
		log.debug("thymeleaf2()실행");
		int n1 = 100000000;
		double n2 = 123.45678;
		double n3 = 0.5;
		Date d = new Date();
		LocalDate localDate = LocalDate.now();
		LocalDateTime localDateTime = LocalDateTime.now();
		String values = "Java, HTML, CSS";
		String name = "김연미";
		int age = 99;
		model.addAttribute("inum", n1);
		model.addAttribute("dnum", n2);
		model.addAttribute("dnum2", n3);
		model.addAttribute("date", d);
		model.addAttribute("localDate", localDate);
		model.addAttribute("localDateTime", localDateTime);
		model.addAttribute("values", values);
		model.addAttribute("name", name);
		model.addAttribute("age", age);
		return "thview/thymeleaf2";
	}

	@GetMapping("thymeleaf3")
	public String thymeleaf3(Model model) {
		log.debug("thymeleaf3()실행");
		String str = "문자열";
		int num = 5;

		ArrayList<String> list = new ArrayList<>();
		list.add("aaa");
		list.add("bbb");
		list.add("ccc");
		list.add(null);
		list.add("ddd");

		ArrayList<Person> people = new ArrayList<>();
		people.add(new Person("박수용", 44, "male"));
		people.add(new Person("조경철", 88, null));
		people.add(null);

		HashMap<String, Object> map = new HashMap<>();
		map.put("product", "키보드");
		map.put("price", 128750);

		model.addAttribute("str", str);
		model.addAttribute("num", num);
		model.addAttribute("list", list);
		model.addAttribute("people", people);
		model.addAttribute("map", map);
		log.debug(String.valueOf(list));
		log.debug(String.valueOf(people));
		log.debug(String.valueOf(map));
		return "thview/thymeleaf3";
	}
}
