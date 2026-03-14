package java_practice.services;

import java.util.Optional;

import java_practice.domain.Member;
import java_practice.repository.MemberRepository;
import java_practice.repository.MemoryMemberRepository;

public class MemberService {

  private final MemberRepository memberRepository = new MemoryMemberRepository(); 

  public Long join(Member member){
    // 같은 이름이 있는 중복 회원 x
    memberRepository.findByName(member.getName()).ifPresent(m-> { throw new IllegalStateException("이미 존재하는 회원입니다.");});

    memberRepository.save(member);
    return member.getId();
  }
}
