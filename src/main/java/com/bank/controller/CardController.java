package com.bank.controller;

import com.bank.entity.CardInfo;
import com.bank.mapper.SavingTypeMapper;
import com.bank.service.impl.CardInfoServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/card")
public class CardController {

    private final CardInfoServiceImpl cardInfoService;
    private final SavingTypeMapper savingTypeMapper;

    public CardController(CardInfoServiceImpl cardInfoService, SavingTypeMapper savingTypeMapper) {
        this.cardInfoService = cardInfoService;
        this.savingTypeMapper = savingTypeMapper;
    }

    // ---- 卡信息查询 ----

    @GetMapping("/query")
    public String toQuery() {
        return "card/query";
    }

    @PostMapping("/query")
    public String query(@RequestParam String cardID, Model model) {
        CardInfo card = cardInfoService.findByCardID(cardID);
        model.addAttribute("card", card);
        return "card/query";
    }

    // ---- 开户（办卡） ----

    @GetMapping("/toOpenCard")
    public String toOpenCard(Model model) {
        model.addAttribute("savingTypes", savingTypeMapper.findAll());
        return "card/open";
    }

    @PostMapping("/openCard")
    @ResponseBody
    public Map<String, Object> openCard(@RequestParam Integer customerID,
                                        @RequestParam Integer savingID,
                                        @RequestParam Double openMoney) {
        return cardInfoService.openCard(customerID, savingID, openMoney);
    }

    // ---- 存款 ----

    @GetMapping("/toDeposit")
    public String toDeposit() {
        return "card/deposit";
    }

    @PostMapping("/deposit")
    @ResponseBody
    public Map<String, Object> deposit(@RequestParam String cardID,
                                       @RequestParam String password,
                                       @RequestParam Double amount,
                                       @RequestParam(defaultValue = "0000") String machine) {
        Map<String, Object> result = new HashMap<>();
        String msg = cardInfoService.deposit(cardID, password, amount, machine);
        result.put("success", "成功".equals(msg));
        result.put("msg", msg);
        return result;
    }

    // ---- 取款 ----

    @GetMapping("/toWithdraw")
    public String toWithdraw() {
        return "card/withdraw";
    }

    @PostMapping("/withdraw")
    @ResponseBody
    public Map<String, Object> withdraw(@RequestParam String cardID,
                                        @RequestParam String password,
                                        @RequestParam Double amount,
                                        @RequestParam(defaultValue = "0000") String machine) {
        Map<String, Object> result = new HashMap<>();
        String msg = cardInfoService.withdraw(cardID, password, amount, machine);
        result.put("success", "成功".equals(msg));
        result.put("msg", msg);
        return result;
    }

    // ---- 转账 ----

    @GetMapping("/toTransfer")
    public String toTransfer() {
        return "card/transfer";
    }

    @PostMapping("/transfer")
    @ResponseBody
    public Map<String, Object> transfer(@RequestParam String fromCardID,
                                        @RequestParam String toCardID,
                                        @RequestParam Double amount,
                                        @RequestParam String password,
                                        @RequestParam(defaultValue = "0000") String machine) {
        Map<String, Object> result = new HashMap<>();
        String msg = cardInfoService.transfer(fromCardID, toCardID, amount, password, machine);
        result.put("success", "成功".equals(msg));
        result.put("msg", msg);
        return result;
    }

    // ---- 修改密码 ----

    @GetMapping("/toChangePwd")
    public String toChangePwd() {
        return "card/change_pwd";
    }

    @PostMapping("/changePwd")
    @ResponseBody
    public Map<String, Object> changePwd(@RequestParam String cardID,
                                         @RequestParam String oldPassword,
                                         @RequestParam String newPassword) {
        Map<String, Object> result = new HashMap<>();
        String msg = cardInfoService.changePassword(cardID, oldPassword, newPassword);
        result.put("success", "成功".equals(msg));
        result.put("msg", msg);
        return result;
    }

    // ---- 挂失 ----

    @GetMapping("/toReportLoss")
    public String toReportLoss() {
        return "card/report_loss";
    }

    @PostMapping("/reportLoss")
    @ResponseBody
    public Map<String, Object> reportLoss(@RequestParam String cardID) {
        Map<String, Object> result = new HashMap<>();
        String msg = cardInfoService.reportLoss(cardID);
        result.put("success", "成功".equals(msg));
        result.put("msg", msg);
        return result;
    }
}
