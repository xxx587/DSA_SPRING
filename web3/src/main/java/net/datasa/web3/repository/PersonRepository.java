package net.datasa.web3.repository;

import net.datasa.web3.domain.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * person 테이블(= person 엔티티)을 사용한 쿼리를 실행
 * public interface Person(이 앞 부분은 엔티티 이름)Repository extends JpaRepository<Person(엔티티), String(PrimaryKey[@Id]로 지정한 필드의 데이터타입)>(이 앞의 <>은 데이터 타입을 제한하기 위한 제네릭)
 * */


@Repository
public interface PersonRepository extends JpaRepository<Person, String> {
	// PersonRepository인 이유는 테이블 하나하나씩 매핑이 되기 때문 >> 테이블 수가 늘어나면 Repository의 수도 늘어난다
}
