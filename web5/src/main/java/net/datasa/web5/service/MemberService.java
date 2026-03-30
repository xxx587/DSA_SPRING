package net.datasa.web5.service;

import net.datasa.web5.domain.dto.JoinRequest;
import net.datasa.web5.domain.dto.MemberDetailResponse;
import net.datasa.web5.domain.dto.MemberInfoResponse;

import java.util.List;

public interface MemberService {
	void test();
	void join(JoinRequest request);
	boolean isValid(String id);
	List<MemberInfoResponse> getList();

	List<MemberInfoResponse> getList(String sort, String direction);

	MemberDetailResponse getMemberDetailById(String id);
//	void delete();
}
