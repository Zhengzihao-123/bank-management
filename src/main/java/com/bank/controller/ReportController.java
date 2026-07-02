package com.bank.controller;

import com.bank.service.impl.ReportServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/report")
public class ReportController {

    private final ReportServiceImpl reportService;

    public ReportController(ReportServiceImpl reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {
        model.addAttribute("data", reportService.getStatistics());
        return "report/statistics";
    }

    @GetMapping("/weeklyNewCards")
    public String weeklyNewCards(Model model) {
        model.addAttribute("list", reportService.getWeeklyNewCards());
        return "report/weekly_cards";
    }

    @GetMapping("/monthTopCard")
    public String monthTopCard(Model model) {
        model.addAttribute("data", reportService.getMonthTopCard());
        return "report/month_top";
    }

    @GetMapping("/lostCustomers")
    public String lostCustomers(Model model) {
        model.addAttribute("list", reportService.getLostCustomers());
        return "report/lost_customers";
    }

    @GetMapping("/lowBalance")
    public String lowBalance(Model model) {
        model.addAttribute("list", reportService.getLowBalance());
        return "report/low_balance";
    }
}
