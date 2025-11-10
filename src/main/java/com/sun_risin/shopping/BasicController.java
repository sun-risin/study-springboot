package com.sun_risin.shopping;

//@Controller 작성 시 필요함, @Controller 후 엔터 시 자동 생성됨
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller // 클래스에 붙이면 아래 클래스에서 서버 기능 제작 가능
public class BasicController {
    // 기본 틀
    @GetMapping("/")    // 메인 페이지 접속 시
    @ResponseBody       // 문자 그대로를 보내게 하는 역할 (파일 보낼 시 삭제)
    String hello(){     // 기능
        return "hello"; // hello 내용 보냄 (페이지에 보임)
    }

    // 하나의 페이지에 한 매핑만, 또 각 매핑에 바로 밑 하나의 메소드만 가능함
    // @GetMapping("/")
    // @ResponseBody
//    String greet(){     // html 보내는 기능
//        return "<h1>반가워용</h1>";
//    }

//    // 위처럼 하거나, html 파일 만들고 그걸 전송할 수도 있다.
//    // 파일을 전송하려면 RespnseBody를 빼야 함
//    // @GetMapping("/")
//    String send(){
//        return "index.html"; // resources/static에 있는 파일!
//                             // 하위 폴더에 있는 파일이라면 폴더명/파일명
//    }
//
//    // 도메인/about 접속 시 기능 작성, about 페이지 생성됨
//    @GetMapping("/about")    // about 페이지 접속 시
//    @ResponseBody
//    String introduce(){     // 소개 기능
//        return "about 페이지";
//    }
//
//    // 숙제 - /date 접속 시 현재 날자와 시간을 보내주는 기능
//    @GetMapping("/date")
//    @ResponseBody
//    String date(){
//        LocalDateTime now = LocalDateTime.now();
//        String formatedNow = now.format(DateTimeFormatter.ofPattern("yyyy.MM.dd(HH:mm:ss)"));
//
//        return formatedNow;
//        // return LocalDateTime.now().toString();
//        // return ZonedDateTime.now().toString();
//    }
}