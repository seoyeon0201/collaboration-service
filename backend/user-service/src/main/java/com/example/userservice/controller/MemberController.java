package com.example.userservice.controller;

import com.example.userservice.dto.*;
import com.example.userservice.service.MemberService;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.userservice.vo.RequestContribution;
import com.example.userservice.vo.ResponseTeamMember;
import com.example.userservice.vo.UserIdList;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.example.userservice.dto.ContributionRes;

import com.example.userservice.dto.GetSocialOAuthRes;
import com.example.userservice.dto.LoginRequest;
import com.example.userservice.dto.MemberDto;
import com.example.userservice.dto.PostMemberRes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/")
@Slf4j
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/health_check")
    public String healthCheck() {
        return "User Service is running";
    }

    //guyujung 추가
    @GetMapping("/user/{userId}")
    public ResponseEntity<ResponseTeamMember> findByUserId(@PathVariable Long userId) {
        ResponseTeamMember result = null;
        result = memberService.findByUserId(userId);
        return ResponseEntity.status(200).body(result);
    }

    /* list에 있는 userId에 해당하는 user 정보 모두 반환 */
    @PostMapping("/users")
    public ResponseEntity<List<ResponseTeamMember>> getUsersInfo(@RequestBody UserIdList userIdList) {
        List<ResponseTeamMember> result = null;
        System.out.println(userIdList);
        try {
            result = memberService.getTeamMembers(userIdList.getUserIdList());

        } catch (Exception ex) {
            log.error(ex.getMessage());
        }
        return ResponseEntity.status(200).body(result);
    }

    /* 팀 멤버 정보와 기여도를 함께 반환 */
    @PostMapping("/users/contribution")
    public ResponseEntity<List<ContributionRes>> getUsersContribution(@RequestBody List<RequestContribution> userList) {
        List<ContributionRes> result = new ArrayList<>();

        try {
            result = memberService.getContributions(userList);

        } catch (Exception ex) {
            log.error(ex.getMessage());
        }
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/accounts/signup")
    public ResponseEntity<PostMemberRes> signUp(@RequestBody MemberDto memberDto) {

        PostMemberRes postMemberRes = memberService.registerUser(memberDto);

        log.info("[LOG] signup result: {}", memberDto.getUser_email());
        log.info("[LOG] signup result: {}", memberDto.getPassword());
        
        if (postMemberRes != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(postMemberRes);
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }
    }

    @GetMapping("/user-info/{userId}")
    public ResponseEntity<UserInfoRes> getHeaderInfo(@PathVariable("userId") Long userId) {
        UserInfoRes member = memberService.findUser(userId);
        return ResponseEntity.status(HttpStatus.OK).body(member);
    }

    @PostMapping("/accounts/login")
    public ResponseEntity<GetSocialOAuthRes> login(@RequestBody LoginRequest loginRequest) {
        GetSocialOAuthRes result = memberService.login(loginRequest.getEmail(), loginRequest.getPassword());
        log.info("[LOG] login result: {}", loginRequest.getEmail());
        log.info("[LOG] login result: {}", loginRequest.getPassword());

        if (result != null) {
            return ResponseEntity.status(HttpStatus.OK).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }

}