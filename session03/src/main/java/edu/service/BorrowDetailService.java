package edu.service;

import edu.model.entity.BorrowDetail;
import java.util.List;

public interface BorrowDetailService {
    BorrowDetail createBorrowDetail(Long borrowId, Long bookId, Integer quantity);
    List<BorrowDetail> getBorrowDetailsByBorrowId(Long borrowId);
}
