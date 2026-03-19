package com.springboot.member;


import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/v1/members")
public class MemberController {
    private final Map<Long, Map<String, Object>> members = new HashMap<>();
    static long id = 2L;


    @PostConstruct
    public void init() {
        Map<String, Object> member1 = new HashMap<>();
        long memberId = 1L;
        member1.put("memberId", memberId);
        member1.put("email", "hgd@gmail.com");
        member1.put("name", "홍길동");
        member1.put("phone", "010-1234-5678");

        members.put(memberId, member1);
    }




    @PostMapping
    public String postMember(@RequestParam("email") String email, @RequestParam("name") String name, @RequestParam("phone") String phone, Model model){

        Map<String, Object> member1 = new HashMap<>();
        long memberId = 1L;
        member1.put("memberId", id++);
        member1.put("email", email);
        member1.put("name", name);
        member1.put("phone", phone);

        members.put(memberId, member1);

        model.addAttribute("email", email);
        model.addAttribute("name", name);
        model.addAttribute("phone", phone);

        return "memberResult";

    }

    @PutMapping("/{member-id}")
    public ResponseEntity<Map<String,Object>> update(@PathVariable("member-id") long memberId){

        if(!members.containsKey(memberId)){
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> member = members.get(memberId);
        member.put("phone", "010-1111-2222");


        return ResponseEntity.ok(members.get(memberId));
    }

    @DeleteMapping ("/{member-id}")
    public ResponseEntity delete(@PathVariable("member-id") long memberId){

        if(!members.containsKey(memberId)){
            return ResponseEntity.notFound().build();
        }
        members.remove(memberId);
        return ResponseEntity.noContent().build();
    }


    
}
