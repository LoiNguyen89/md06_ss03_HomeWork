package edu.service.impl;
import edu.model.entity.Borrow;
import edu.model.entity.Member;
import edu.repository.BorrowRepository;
import edu.repository.MemberRepository;
import edu.service.BorrowService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;
    private final MemberRepository memberRepository;

    public BorrowServiceImpl(BorrowRepository borrowRepository, MemberRepository memberRepository) {
        this.borrowRepository = borrowRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public Borrow createBorrow(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with id " + memberId));

        Borrow borrow = new Borrow();
        borrow.setMember(member);
        borrow.setBorrowDate(LocalDateTime.now());

        return borrowRepository.save(borrow);
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepository.findAll();
    }
}
