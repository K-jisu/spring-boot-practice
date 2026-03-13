package java_practice.repository;

import java.util.List;
import java.util.Optional;

import java_practice.domain.Member;

public interface MemberRepository {
  Member save(Member member);
  Optional<Member> findById(Long id);
  Optional<Member> findByName(String name);
  List<Member> findAll();

}
