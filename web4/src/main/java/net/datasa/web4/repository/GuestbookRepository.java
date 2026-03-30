package net.datasa.web4.repository;

import net.datasa.web4.domain.entity.GuestbookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestbookRepository extends JpaRepository<GuestbookEntity, Integer> {//entity에서 지정한 @id의 데이터타입을 2번째 인자로 주면 됨
	
	
}
