package com.example.ImageDemo.product;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DemoController {

    @GetMapping("/login")
    public String getLogin(){
        return  "login";
    }

    @PostMapping("/do-login")
    public String getDoLogin(@RequestParam String username,
                             HttpSession session){
        session.setAttribute("username",username);
        return  "login";
    }

    @GetMapping("/dashboard")
    @ResponseBody
    public String getDashboard(HttpSession session){
        String username = (String)session.getAttribute("username");
        return username;
    }


}
