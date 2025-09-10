package edu.service.impl;

import edu.model.entity.Member;
import edu.repository.MemberRepository;
import edu.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    private MemberRepository memberRepository;

    @Override
    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    @Override
    public Member findById(Long id) {
        return memberRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Khong ton tai member " + id));

    }

    @Override
    public Member save(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public Member update(Long id, Member member) {
        if (!memberRepository.existsById(member.getId())) {
            throw new NoSuchElementException("Khong ton tai member " + member.getId());
        }
        return memberRepository.save(member);
    }


    ;

    @Override
    public void deleteMember(Long id) {
        memberRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Khong ton tai member "+id));
        memberRepository.deleteById(id);

    }
}
