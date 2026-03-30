package net.datasa.web3.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web3.domain.dto.PersonRequest;
import net.datasa.web3.domain.dto.PersonResponse;
import net.datasa.web3.domain.entity.Person;
import net.datasa.web3.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class PersonService {
	
	private final PersonRepository personRepository;
	
	public void test() {
		Person entity = new Person();
		entity.setId("ddd");
		entity.setName("김철수");
		entity.setAge(99);
		log.debug(String.valueOf(entity));
		//임의의 데이터를 엔티티로 생성하고 출력
		
		personRepository.save(entity);
		
	}
	
	/**
	 * @param request 저장할 정보를 담은 객체
	 * */
	
	public void insert(PersonRequest request) {
		// request에서 값 세게 꺼내기, 엔티티에 담기
//		Person entity = new Person();
//		entity.setId(request.getId());
//		entity.setName(request.getName());
//		entity.setAge(request.getAge());
		
		// DB에 넣는다
		personRepository.save(request.toEntity());
	}
	
	/**
	 * id로 1명 조회
	 * @param id 조회할 아이디
	 * @return 해당 사용자 정보 또는 없는 경우는 null
	 * */
	public PersonResponse select(String id) {
		// 자바 Optional: 값이 있을수도 있고 없을수도 있는 상황을 명시적으로 표현하기 위한 객체
		Person person = personRepository.findById(id).orElse(null);
		PersonResponse response = new PersonResponse();
		return PersonResponse.fromEntity(person);
//		response.setId(person.getId());
//		response.setName(person.getName());
//		response.setAge(person.getAge());
//		return response;
	}
	
	/**
	 * 모든 사용자정보 조회
	 * @return 사용자 정보가 담긴 객체의 리스트
	 */
//	public List<PersonResponse> selectAll() {
//		List<Person> people = personRepository.findAll();
//		List<PersonResponse> responseList = new ArrayList<>();
//		for (Person entity: people) {
//
////			PersonResponse response = new PersonResponse();
////			response.setId(entity.getId());
////			response.setName(entity.getName());
////			response.setAge(entity.getAge());
//			responseList.add(PersonResponse.fromEntity(entity));
//		}
//		return responseList;
//	}
	
	

	public List<PersonResponse> selectAll() {
		return personRepository.findAll().stream().map(PersonResponse::fromEntity).toList();
	}
	
	/**
	 * ID를 하나 받아서 삭제를 해주는 메서드
	 * @param id 삭제할 아이디
	 * @return 삭제 여부 참/거짓
	 * */
	public boolean delete(String id) {
//		personRepository.deleteById(id);
		Person person = personRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(id+"를 찾을 수 없습니다"));
		
//		if (person == null) {
//			return false;
//		}
		personRepository.delete(person);
		return true;
		
	}
	
	
	public void update(PersonRequest dto) throws Exception {
		Person person = personRepository.findById(dto.getId()).orElseThrow(() -> {
			return new EntityNotFoundException();
			});
		
//		if (person == null) {
//			log.debug("수정할 정보 없음");
//			return;
//		}
		
		log.debug("수정 전: {}", person);
		person.setName(dto.getName());
		person.setAge(dto.getAge());
//		personRepository.save(person); 안해도 수정이 됨
		log.debug("수정 전: {}", person);
		
	}
}
