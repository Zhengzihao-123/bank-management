package com.bank.service.impl;

import com.bank.entity.CardInfo;
import com.bank.mapper.CardInfoMapper;
import com.bank.mapper.SavingTypeMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CardInfoServiceImpl {

    private final CardInfoMapper cardInfoMapper;
    private final SavingTypeMapper savingTypeMapper;

    public CardInfoServiceImpl(CardInfoMapper cardInfoMapper, SavingTypeMapper savingTypeMapper) {
        this.cardInfoMapper = cardInfoMapper;
        this.savingTypeMapper = savingTypeMapper;
    }

    public CardInfo findByCardID(String cardID) {
        return cardInfoMapper.findByCardID(cardID);
    }

    public List<CardInfo> findAllWithCustomer() {
        return cardInfoMapper.findAllWithCustomer();
    }

    /**
     * 开户（生成卡号 + 插入记录）
     */
    @Transactional
    public Map<String, Object> openCard(Integer customerID, Integer savingID, Double openMoney) {
        Map<String, Object> result = new HashMap<>();

        // 1. 调用存储过程生成卡号
        Map<String, Object> genParams = new HashMap<>();
        genParams.put("cardID", null);
        cardInfoMapper.callGenerateCardID(genParams);
        String newCardID = (String) genParams.get("cardID");

        // 2. 插入新卡
        CardInfo card = new CardInfo();
        card.setCardID(newCardID);
        card.setSavingID(savingID);
        card.setOpenMoney(openMoney);
        card.setBalance(openMoney);
        card.setCustomerID(customerID);
        cardInfoMapper.insert(card);

        result.put("success", true);
        result.put("cardID", newCardID);
        return result;
    }

    /**
     * 存款（调用存储过程）
     */
    public String deposit(String cardID, String password, Double amount, String machine) {
        Map<String, Object> params = new HashMap<>();
        params.put("cardID", cardID);
        params.put("password", password);
        params.put("tradeMoney", amount);
        params.put("tradeType", "存入");
        params.put("machine", machine);
        params.put("result", null);

        cardInfoMapper.callDepositWithdraw(params);
        return (String) params.get("result");
    }

    /**
     * 取款（调用存储过程）
     */
    public String withdraw(String cardID, String password, Double amount, String machine) {
        Map<String, Object> params = new HashMap<>();
        params.put("cardID", cardID);
        params.put("password", password);
        params.put("tradeMoney", amount);
        params.put("tradeType", "支取");
        params.put("machine", machine);
        params.put("result", null);

        cardInfoMapper.callDepositWithdraw(params);
        return (String) params.get("result");
    }

    /**
     * 转账（调用存储过程）
     */
    public String transfer(String fromCardID, String toCardID, Double amount,
                           String password, String machine) {
        Map<String, Object> params = new HashMap<>();
        params.put("fromCardID", fromCardID);
        params.put("toCardID", toCardID);
        params.put("amount", amount);
        params.put("password", password);
        params.put("machine", machine);
        params.put("result", null);

        cardInfoMapper.callTransfer(params);
        return (String) params.get("result");
    }

    /**
     * 修改密码
     */
    @Transactional
    public String changePassword(String cardID, String oldPassword, String newPassword) {
        CardInfo card = cardInfoMapper.findByCardID(cardID);
        if (card == null) return "卡号不存在";
        if (!card.getPassword().equals(oldPassword)) return "原密码错误";
        if (newPassword.length() != 6) return "密码必须为6位数字";

        cardInfoMapper.updatePassword(cardID, newPassword);
        return "成功";
    }

    /**
     * 挂失
     */
    @Transactional
    public String reportLoss(String cardID) {
        CardInfo card = cardInfoMapper.findByCardID(cardID);
        if (card == null) return "卡号不存在";
        if ("是".equals(card.getIsReportLoss())) return "该卡已挂失";

        cardInfoMapper.updateReportLoss(cardID, "是");
        return "成功";
    }

    // ---- SQL 业务查询 ----

    public List<Map<String, Object>> findWeeklyNewCards() {
        return cardInfoMapper.findWeeklyNewCards();
    }

    public List<Map<String, Object>> findLostCustomers() {
        return cardInfoMapper.findLostCustomers();
    }

    public List<Map<String, Object>> findLowBalance() {
        return cardInfoMapper.findLowBalance();
    }
}
