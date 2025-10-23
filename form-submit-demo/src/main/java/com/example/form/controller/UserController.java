package com.example.form.controller;

import com.example.form.model.UserForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "form";
    }

    @PostMapping("/submit")
    public String submit(@ModelAttribute("userForm") UserForm userForm, Model model) {
        model.addAttribute("message", "提交成功：" + userForm.getName() + ", 年龄 " + userForm.getAge());
        return "result";
    }
}
