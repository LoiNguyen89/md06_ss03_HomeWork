package edu.controller;

import edu.model.entity.BorrowDetail;
import edu.service.BorrowDetailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrow-details")
public class BorrowDetailController {

    private final BorrowDetailService borrowDetailService;

    public BorrowDetailController(BorrowDetailService borrowDetailService) {
        this.borrowDetailService = borrowDetailService;
    }

    @PostMapping
    public ResponseEntity<BorrowDetail> createBorrowDetail(
            @RequestParam Long borrowId,
            @RequestParam Long bookId,
            @RequestParam Integer quantity) {
        BorrowDetail detail = borrowDetailService.createBorrowDetail(borrowId, bookId, quantity);
        return ResponseEntity.ok(detail);
    }

    @GetMapping("/by-borrow")
    public ResponseEntity<List<BorrowDetail>> getBorrowDetailsByBorrowId(@RequestParam Long borrowId) {
        List<BorrowDetail> details = borrowDetailService.getBorrowDetailsByBorrowId(borrowId);
        return ResponseEntity.ok(details);
    }
}
