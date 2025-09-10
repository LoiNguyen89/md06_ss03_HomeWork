package edu.service;

import edu.model.entity.Member;

import java.util.List;

public interface MemberService {
    List<Member> findAll();
    Member findById(Long id);
    Member save(Member member);
    Member update(Long id, Member member);
    void deleteMember(Long id);
}
