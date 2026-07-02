package com.bank.controller;

import com.bank.entity.CardInfo;
import com.bank.mapper.CardInfoMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestController {

    private final CardInfoMapper cardInfoMapper;

    public TestController(CardInfoMapper cardInfoMapper) {
        this.cardInfoMapper = cardInfoMapper;
    }

    @GetMapping("/test")
    public String test() {
        return "Test OK";
    }

    @GetMapping("/test-db")
    public String testDb() {
        try {
            List<CardInfo> cards = cardInfoMapper.findAllWithCustomer();
            return "DB Query OK, count: " + cards.size();
        } catch (Exception e) {
            return "DB Query Failed: " + e.getMessage();
        }
    }
}