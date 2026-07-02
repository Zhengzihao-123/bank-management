package com.bank.controller;

import com.bank.entity.Customer;
import com.bank.service.impl.CustomerServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerServiceImpl customerService;

    public CustomerController(CustomerServiceImpl customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customer/list";
    }

    @GetMapping("/open")
    public String toOpen() {
        return "customer/open";
    }

    @PostMapping("/open")
    @ResponseBody
    public Map<String, Object> open(Customer customer) {
        Map<String, Object> result = new HashMap<>();
        String msg = customerService.openAccount(customer);
        result.put("success", "成功".equals(msg));
        result.put("msg", msg);
        if ("成功".equals(msg)) {
            result.put("customerID", customer.getCustomerID());
        }
        return result;
    }
}
