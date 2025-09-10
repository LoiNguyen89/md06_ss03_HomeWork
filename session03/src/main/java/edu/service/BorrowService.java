package edu.service;
import edu.model.entity.Borrow;
import java.util.List;
public interface BorrowService {
    Borrow createBorrow(Long memberId);
    List<Borrow> getAllBorrows();
}
