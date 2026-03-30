package net.datasa.web6.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.datasa.web6.domain.dto.CommentDTO;
import net.datasa.web6.domain.entity.CommentEntity;
import net.datasa.web6.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CommentService {

	private final CommentRepository repository;

	/**
	 * 댓글 목록 가져오기
	 * @return 댓글목록 DTO list
	 */
	public List<CommentDTO> getList(){
		List<CommentEntity> entityList = repository.findAll();
		List<CommentDTO> dtoList = new ArrayList<>();
		for (CommentEntity entity :entityList){
			CommentDTO dto = CommentDTO.builder()
					.comment(entity.getComment())
					.name(entity.getName())
					.num(entity.getNum())
					.build();
			dtoList.add(dto);
		}
		return dtoList;
	}
	/**
	 * 댓글 저장처리
	 * @param dto 저장할 댓글 정보
	 */
	public void create(CommentDTO dto){
		CommentEntity entity = CommentEntity.builder()
				.comment(dto.getComment())
				.name(dto.getName())
				.num(dto.getNum())
				.build();
		repository.save(entity);
	}
	/**
	 * 특정댓글 삭제처리
	 * @param num 삭제할 댓글의 번호
	 */
	public void delete(Integer num){
		CommentEntity entity = repository.findById(num)
				.orElseThrow(()->new EntityNotFoundException("삭제하려는 댓글이 존재하지 않습니다"));
		repository.delete(entity);
	}
	/**
	 * 특정댓글 수정처리
	 * @param dto 수정할 대상을 지정하는 값과 수정할 내용들을 담고있는 객체 UpdateRequest
	 */
	public void update(CommentDTO dto){
		CommentEntity entity = repository.findById(dto.getNum())
				.orElseThrow(()->new EntityNotFoundException("수정할 댓글이 존재하지 않습니다"));

		/*
		 * PATCH(부분수정)요청 기준 검사할 내용
		 * - '변경이 일어나는 부분만 값이 전달'하는 요청
		 * 값이 존재하는 필드만 선택적으로 반영
		 * - null 체크 후 set
		 */
		if(dto.getComment() != null){
			entity.setComment(dto.getComment());
		}
		/*
		 * PUT(전체수정)요청 기준 검사할 내용
		 * - 필수값 누락 여부 (누락값이 있으면 예외 발생)
		 * - 변경불가 컬럼
		 * if(dto.getComment()==null){
		 * 	throw new IllegalArgumentException("내용은 필수입니다");
		 * }
		 */
	}
}
