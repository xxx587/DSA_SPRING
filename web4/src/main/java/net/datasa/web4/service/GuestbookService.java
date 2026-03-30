package net.datasa.web4.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web4.domain.dto.GuestbookInsertRequest;
import net.datasa.web4.domain.dto.GuestbookListResponse;
import net.datasa.web4.domain.dto.GuestbookUpdateRequest;
import net.datasa.web4.domain.entity.GuestbookEntity;
import net.datasa.web4.repository.GuestbookRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class GuestbookService {
	
	private final GuestbookRepository repository;
	
	/**
	 * 테스트용 메서드
	 * 임의의 엔티티를 생성하여 DB에 저장해 달라
	 */
	public void test() {
		//임의의 엔티티 생성 >> 한 줄의 레코드 생성
		GuestbookEntity entity = GuestbookEntity.builder()
				.name("임의의 이름")
				.password("2222")
				.message("글 저장 테스트")
				.build();
		
		//리포지토리에게 엔티티를 저장하라고 하기
		repository.save(entity);
		
	}
	
	/**
	 * 사용자 입력 데이터를 담은 객체를 인자로 받아서 엔티티를 생성한 다음 그 엔티티를 테이블에 넣어주기
	 * @param dto 사용쟈 입력 데이터
	 * */
	public void insert(GuestbookInsertRequest dto) {
		GuestbookEntity entity = GuestbookEntity.builder()
				.name(dto.getName())
				.password(dto.getPassword())
				.message(dto.getMessage())
				//빌더를 사용해서 넣게 되면 새 레ㅗ드를 생성
				.build();
		repository.save(entity);
	}
	
	public List<GuestbookListResponse> getList() {
		List<GuestbookEntity> entitylist = repository.findAll();
		List<GuestbookListResponse> dtolist= new ArrayList<>();
		//계층간 데이터를 주고받기 위한 형태 변환
		for (GuestbookEntity entity: entitylist) {
			GuestbookListResponse dto = GuestbookListResponse.builder()
					.num(entity.getNum())
					.name(entity.getName())
					.password(entity.getPassword())
					.message(entity.getMessage())
					.inputdate(entity.getInputdate())
					.build();
			dtolist.add(dto);
		}
		return dtolist;
	}
	
	/**
	 * 글 번호와 비밀번호를 전달 받아서 글을 삭제하는 처리
	 * @param num 삭제할 글 번호
	 * @param password 작성시 입력한 비밀번호
	 * */
	public void delete(Integer num, String password) {
		//삭제할 대상 레코드 있는지 확인하기
		GuestbookEntity entity = repository.findById(num).orElseThrow(() -> new EntityNotFoundException(num + "번의 글이 없습니다"));
		log.debug("삭제할 엔티티 불러오기: {}", entity);
		//비밀번호 일치 여부 확인하기
		if (!entity.getPassword().equals(password)) {
			throw new RuntimeException(num + "번 글을 삭제하려고 했으나 비밀번호가 일치하지 않음");
		}
		//삭제처리 완료해 주기
		repository.delete(entity);

	}
	
	//레코드 한 줄 읽어오기
	public GuestbookListResponse select(Integer num) {
		GuestbookEntity entity = repository.findById(num).orElseThrow(() -> new EntityNotFoundException(num + "번의 글이 없습니다"));
//		log.debug("삭제할 엔티티 불러오기: {}", entity);
//		//비밀번호 일치 여부 확인하기
//		if (!entity.getPassword().equals(num)) {
//			throw new RuntimeException(num + "번 글을 삭제하려고 했으나 비밀번호가 일치하지 않음");
//		}
		
		GuestbookListResponse dto =  GuestbookListResponse.builder()
				.num(entity.getNum())
				.name(entity.getName())
				.password(entity.getPassword())
				.message(entity.getMessage())
				.inputdate(entity.getInputdate())
				.build();
		log.debug("수정 전에 보여줄 기존 데이터: {}", dto);
		
		return dto;
	}
	
	/**
	 * 폼데이터로 수정된 값을 받아서 dto객체로 넘겨받음
	 * @param request 수정할 내용이 담긴 객체
	 * */
	@Transactional //트랜잭션 단위로 처리하겠다
	public void update(GuestbookUpdateRequest request) {
		GuestbookEntity entity = repository.findById(request.getNum()).orElseThrow(() -> new EntityNotFoundException(request.getNum() + "번의 글이 없습니다"));
		log.debug("수정 전 내용 확인하기: {}", entity);
		
		if (!entity.getPassword().equals(request.getPassword())) {
			throw new RuntimeException(request.getNum() + "번 글을 수정하려고 했으나 비밀번호가 일치하지 않음");
		}
		
		entity.setName(request.getName());
		entity.setMessage(request.getMessage());
		
		log.debug("수정 내용 확인하기: {}", entity);
		repository.save(entity);
	}
}
