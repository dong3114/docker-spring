package com.example.spring_docker;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class AppController {
    @Autowired
    private MemberMapper mapper;

    @GetMapping("/hello")
    public String hello() {
        return "Hello Docker";
    }

    @GetMapping("/members")
    public List<MemberVO> selectListMember() {
        return mapper.selectAllMemberList();
    }
    
    
}
