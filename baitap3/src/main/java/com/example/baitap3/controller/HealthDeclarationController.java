package com.example.baitap3.controller;

import com.example.baitap3.model.HealthDeclaration;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HealthDeclarationController {

    private HealthDeclaration declaration = new HealthDeclaration();

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("declaration", declaration);
        model.addAttribute("genders", new String[]{"Nam", "Nữ", "Khác"});
        return "form";
    }

    @PostMapping("/submit")
    public String submitForm(@Valid @ModelAttribute("declaration") HealthDeclaration declaration,
                             BindingResult bindingResult,
                             Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("genders", new String[]{"Nam", "Nữ", "Khác"});
            return "form";
        }

        this.declaration = declaration;
        return "result";
    }
}
