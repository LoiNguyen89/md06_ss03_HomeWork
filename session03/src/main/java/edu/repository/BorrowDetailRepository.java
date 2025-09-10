package edu.repository;

import edu.model.entity.BorrowDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowDetailRepository extends JpaRepository<BorrowDetail, Long> {
    List<BorrowDetail> findByBorrow_Id(Long borrowId);
}
