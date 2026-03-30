package net.datasa.web5.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web5.domain.dto.JoinRequest;
import net.datasa.web5.domain.dto.MemberDetailResponse;
import net.datasa.web5.domain.dto.MemberInfoResponse;
import net.datasa.web5.domain.entity.MemberEntity;
import net.datasa.web5.repository.MemberRepository;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j    // 로그ㅜ!!!!!!
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

	// 회원 리포지토리 주입받기
	private final MemberRepository memberRepository;

	// 암호화 인코더
	private final BCryptPasswordEncoder passwordEncoder;

	@Override
	public void test() {
		log.debug("테스트메서드실행^^");
		// 임의의 엔티티를 생성해서
		MemberEntity member = MemberEntity.builder()
				.memberId("bbb")
				.memberPassword("2222")
				.memberName("서bbb")
				.email("bbb@bbb")
				.phone("010-2222")
				.address("부산역")
				.enabled(true)
				.rolename("ROLE_USER")
				.build();
		// save 할거예요!
		memberRepository.save(member);
	}

	@Override
	public void join(JoinRequest request) {
		String encodedPW = passwordEncoder.encode(request.getMemberPassword());

		MemberEntity member = MemberEntity.builder()
				.memberId(request.getMemberId())
				.memberPassword(encodedPW)
				.memberName(request.getMemberName())
				.email(request.getEmail())
				.phone(request.getPhone())
				.address(request.getAddress())
				.enabled(true)        // 활성상태설정
				.rolename("ROLE_USER")    // 기본 롤 설정
				.build();
		memberRepository.save(member);
	}

	/**
	 * 가입시 아이디 중복 확인
	 *  참을 반환하면 사용해도 된다는 뜻
	 *  거짓을 반환하면 사용하면 안된다는 뜻
	 * @param id 존재 여부를 확인할 아이디
	 * @return 사용 가능 여부
	 */
	@Override
	public boolean isValid(String id) {
		// 레코드의 존재 여부를 참 거짓으로 가져옴 (existsById의 결과가 참이면 사용할 수 없는 아이디라는 뜻)
		return !memberRepository.existsById(id);
	}

	@Override
	public List<MemberInfoResponse> getList() {
		return memberRepository.findAll(Sort.by(Sort.Direction.ASC, "memberId")).stream()
				.map(MemberInfoResponse::fromEntity)
//				.sorted(Comparator.comparing(MemberInfoResponse::getMemberId).reversed())
				.toList();
	}

	@Override
	public List<MemberInfoResponse> getList(String sort, String direction) {
		return memberRepository.findAll(Sort.by(Sort.Direction.ASC, sort)).stream()
				.map(MemberInfoResponse::fromEntity)
//				.sorted(Comparator.comparing(MemberInfoResponse::getMemberId).reversed())
				.toList();
	}

	@Override
	public MemberDetailResponse getMemberDetailById(String id) {
		MemberEntity entity = memberRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(id + "존재하지 않는 ID입니다."));
		return MemberDetailResponse.fromEntity(entity);
	}
}
