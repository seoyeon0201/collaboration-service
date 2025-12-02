package com.example.userservice.service;

import com.example.userservice.dto.ContributionRes;
import com.example.userservice.dto.GetSocialOAuthRes;
import com.example.userservice.dto.MemberDto;
import com.example.userservice.dto.PostMemberRes;

import com.example.userservice.dto.UserInfoRes;

import com.example.userservice.entity.Member;
import com.example.userservice.repository.MemberRepository;
import com.example.userservice.utils.JwtService;
import com.example.userservice.vo.RequestContribution;
import com.example.userservice.vo.ResponseTeamMember;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class MemberService {
    private final MemberRepository memberRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ResponseTeamMember findByUserId(Long userId){
        Optional<Member> member= memberRepository.findById(userId);
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(member.get(), ResponseTeamMember.class);
    }

    public List<ResponseTeamMember> getTeamMembers (List<Long> userIdList){
        List<ResponseTeamMember> teamMembers = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();
        userIdList.forEach(v -> {
            Optional<Member> member = memberRepository.findById(v);
            if(member.isPresent()){
                teamMembers.add(modelMapper.map(member.get(), ResponseTeamMember.class));
            }
        });
        return teamMembers;
    }

    public List<ContributionRes> getContributions (List<RequestContribution> userList){
        List<ContributionRes> teamMembers = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();
        userList.forEach(v -> {
            Optional<Member> member = memberRepository.findById(v.getId());
            if(member.isPresent()){
                ContributionRes memberInfo = modelMapper.map(member.get(), ContributionRes.class);
                memberInfo.setContribution(v.getContribution());
                teamMembers.add(memberInfo);
            }
        });
        return teamMembers;
    }

    /**
     * 이메일로 찾은 사용자 id(PK) 반환
     */
    public Member getUser(String email){
        Optional <Member> member = memberRepository.findByEmail(email);
        if (member.isPresent()){
            return member.get();
        } else {
            return null;
        }
    }

    public PostMemberRes registerUser(MemberDto memberDto){
        if(getUser(memberDto.getUser_email()) != null){
            log.error("이미 가입된 회원입니다.");
            return null;
        }

        // 비밀번호 필수 검증
        if (memberDto.getPassword() == null || memberDto.getPassword().isEmpty()) {
            log.error("비밀번호가 입력되지 않았습니다.");
            return null;
        }
        
        String encodedPassword = passwordEncoder.encode(memberDto.getPassword());
        
        // 기본값 설정: ID와 password만 입력받은 경우
        String name = (memberDto.getUser_name() != null && !memberDto.getUser_name().isEmpty()) 
                ? memberDto.getUser_name() 
                : memberDto.getUser_email().split("@")[0]; // 이메일 앞부분을 이름으로 사용
        String role = (memberDto.getRole() != null && !memberDto.getRole().isEmpty()) 
                ? memberDto.getRole() 
                : "USER"; // 기본 역할
        int studentNumber = (memberDto.getStudent_number() != null) 
                ? memberDto.getStudent_number() 
                : 0;
        
        Member member = Member.builder()
                .email(memberDto.getUser_email())
                .name(name)
                .role(role)
                .department(memberDto.getDepartment())
                .university(memberDto.getUniversity())
                .studentNumber(studentNumber)
                .pictureUrl(memberDto.getPicture_url())
                .password(encodedPassword)
                .build();

        Member postMember = memberRepository.save(member);

        Long id = postMember.getId();
        String savedRole = member.getRole();

        String jwtToken = jwtService.createJwt(id, savedRole);
        log.info("[LOG] jwtToken: {}", jwtToken);
        PostMemberRes postMemberRes = new PostMemberRes(jwtToken, id, savedRole);
        return postMemberRes;
    }

    public UserInfoRes findUser(Long userId){
        Optional<Member> member = memberRepository.findById(userId);

        if(member.isPresent()){
            ModelMapper modelmapper = new ModelMapper();
            return modelmapper.map(member.get(), UserInfoRes.class);
        }
        return null;
    }

    /**
     * 이메일과 비밀번호로 로그인
     */
    public GetSocialOAuthRes login(String email, String password) {
        Member member = getUser(email);
        if (member == null) {
            log.error("존재하지 않는 이메일입니다.");
            return null;
        }
        
        if (member.getPassword() == null || !passwordEncoder.matches(password, member.getPassword())) {
            log.error("비밀번호가 일치하지 않습니다.");
            return null;
        }
        
        Long user_id = member.getId();
        String role = member.getRole();
        String jwtToken = jwtService.createJwt(user_id, role);
        
        return new GetSocialOAuthRes(jwtToken, user_id, email, member.getPictureUrl(), role);
    }

}
