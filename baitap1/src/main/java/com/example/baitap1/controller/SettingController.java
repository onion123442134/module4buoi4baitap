package com.example.baitap1.controller;

import com.example.baitap1.model.Setting;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SettingController {

    private Setting setting = new Setting(
            "English",
            25,
            false,
            "Thor\nKing, Asgard"
    );

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("setting", setting);
        model.addAttribute("languages", new String[]{"English", "Vietnamese", "Japanese", "Chinese"});
        model.addAttribute("pageSizes", new Integer[]{5, 10, 15, 25, 50, 100});
        return "edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Setting newSetting, Model model) {
        this.setting = newSetting;
        model.addAttribute("setting", setting);
        return "result";
    }
}
