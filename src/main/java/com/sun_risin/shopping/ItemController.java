package com.sun_risin.shopping;
// 상품 관련 API 모음. 이 클래스 타 파일에서 쓰려면 package 경로 적기

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ItemController {
    // /list 페이지 접속 시 상품 목록 페이지 보내주기
    @GetMapping("/list")
    String list(Model model){
        model.addAttribute("name", "캉캉");
        return "list.html";
    }
}
