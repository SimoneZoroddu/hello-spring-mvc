package org.lessons.java.hello_spring.hello_spring_mvc.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class HomeController {

    @GetMapping("/")
    public String getHome() {
        return "home";
    }

    @GetMapping("/login")
    public String getLogin(
            @RequestParam(name = "name") String name,
            @RequestParam(name = "surname") String surname, Model model) {

        model.addAttribute("name", name);
        model.addAttribute("surname", surname);

        return "login";
    }
    @GetMapping("/posts")
    public String getPosts(
            @RequestParam(name = "namepost") String namepost,
            @RequestParam(name = "author") String author, Model model) {

        model.addAttribute("namepost", namepost);
        model.addAttribute("author", author);
        model.addAttribute("currentDate", LocalDateTime.now());

        return "posts";
    }

}
