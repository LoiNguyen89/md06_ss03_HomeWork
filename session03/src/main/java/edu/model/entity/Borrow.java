package edu.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@Entity
@Table(name = "borrows")
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private LocalDateTime borrowDate = LocalDateTime.now();

    private LocalDateTime returnDate;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

}
