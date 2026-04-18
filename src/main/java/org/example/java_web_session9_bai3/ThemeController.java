package org.example.java_web_session9_bai3;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    //trang chủ đọc lại cấu hình
    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {

        if (!"light".equals(theme) && !"dark".equals(theme)) {
            theme = "light";
        }

        model.addAttribute("theme", theme);

        return "home-page";
    }

    // đổi giao diện
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        //chỉ cho phép light/dark
        if (!"light".equals(theme) && !"dark".equals(theme)) {
            theme = "light";
        }

        Cookie cookie = new Cookie("theme", theme);

        // 30 ngày = 60 * 60 * 24 * 30
        cookie.setMaxAge(60 * 60 * 24 * 30);

        cookie.setPath("/");

        //chống XSS
        cookie.setHttpOnly(true);

        response.addCookie(cookie);

        return "redirect:/";
    }
}


//1. Nên Cookie
//- Cookie:
// + Lưu ở phía trình duyệt (client)
// + Có thể set maxAge = 30 ngày -> “tắt máy vẫn nhớ”
// + Mỗi request tự động gửi lên server -> tiện đọc lại

//- Session:
// + Lưu trên server (RAM)
// + chết khi đóng trình duyệt
// + Không đáp ứng yêu cầu “nhớ 30 ngày”

//=> bắt buộc dùng Cookie

//2. Chống XSS (hacker đọc/sửa cookie bằng JS)
//- Kẻ xấu có thể dùng: document.cookie
//- Cách chặn:
//Bật cờ HttpOnly: cookie.setHttpOnly(true);
//-> JS không đọc được cookie nữa -> chặn XSS