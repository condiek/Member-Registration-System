package com.example.assesmenttwo.controller;

import com.example.assesmenttwo.dto.MemberDetailsDTO;
import com.example.assesmenttwo.dto.RegisterMemberRequestDTO;
import com.example.assesmenttwo.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService){
        this.memberService = memberService;
    }

    @PostMapping("/register")
    public ResponseEntity<MemberDetailsDTO> registerMember(
            @RequestBody RegisterMemberRequestDTO request){

        MemberDetailsDTO response = memberService.registerMember(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}