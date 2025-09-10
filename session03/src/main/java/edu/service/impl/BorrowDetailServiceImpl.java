package edu.service.impl;

import edu.model.entity.Book;
import edu.model.entity.Borrow;
import edu.model.entity.BorrowDetail;
import edu.repository.BookRepository;
import edu.repository.BorrowDetailRepository;
import edu.repository.BorrowRepository;
import edu.service.BorrowDetailService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowDetailServiceImpl implements BorrowDetailService {

    private final BorrowDetailRepository borrowDetailRepository;
    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;

    public BorrowDetailServiceImpl(BorrowDetailRepository borrowDetailRepository,
                                   BorrowRepository borrowRepository,
                                   BookRepository bookRepository) {
        this.borrowDetailRepository = borrowDetailRepository;
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public BorrowDetail createBorrowDetail(Long borrowId, Long bookId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Borrow borrow = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new RuntimeException("Borrow not found with id " + borrowId));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + bookId));

        BorrowDetail detail = new BorrowDetail();
        detail.setBorrow(borrow);
        detail.setBook(book);
        detail.setQuantity(quantity);

        return borrowDetailRepository.save(detail);
    }

    @Override
    public List<BorrowDetail> getBorrowDetailsByBorrowId(Long borrowId) {
        return borrowDetailRepository.findByBorrow_Id(borrowId);
    }
}
