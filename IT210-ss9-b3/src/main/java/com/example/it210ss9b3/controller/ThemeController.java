package com.example.it210ss9b3.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam String theme,
            HttpServletResponse response
    ) {

        // tạo cookie
        Cookie cookie = new Cookie("theme", theme);

        // sống 30 ngày (30 * 24 * 60 * 60)
        cookie.setMaxAge(30 * 24 * 60 * 60);

        // chống XSS
        cookie.setHttpOnly(true);

        // chỉ gửi qua HTTPS (nếu deploy thật)
        cookie.setSecure(true);

        // path toàn web
        cookie.setPath("/");

        response.addCookie(cookie);

        return "Theme updated";
    }
}