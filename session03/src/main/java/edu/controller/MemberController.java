package edu.controller;

import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.Author;
import edu.model.entity.Member;
import edu.repository.MemberRepository;
import edu.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private MemberService memberService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Member>>> getMembers() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list members successfully!",
                memberService.findAll(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<ApiDataResponse<Member>> addMember(@RequestBody Member member) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Added member successfully!",
                memberService.save(member),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Member>> updateMember(@PathVariable Long id, @RequestBody Member member) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Updated member successfully!",
                memberService.update(id, member),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Author>> deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Deleted member successfully!",
                null,
                null,
                HttpStatus.NO_CONTENT
        ), HttpStatus.NO_CONTENT);
    }
}
