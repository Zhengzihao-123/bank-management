package com.bank.controller;

import com.bank.service.impl.CardInfoServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    private final CardInfoServiceImpl cardInfoService;

    public IndexController(CardInfoServiceImpl cardInfoService) {
        this.cardInfoService = cardInfoService;
    }

    @GetMapping("/")
    public String index(Model model) {
        // 首页概览数据
        model.addAttribute("cardList", cardInfoService.findAllWithCustomer());
        return "index";
    }
}
