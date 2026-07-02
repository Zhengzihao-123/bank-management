package com.bank.service.impl;

import com.bank.mapper.CardInfoMapper;
import com.bank.mapper.TransInfoMapper;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl {

    private final CardInfoMapper cardInfoMapper;
    private final TransInfoMapper transInfoMapper;

    public ReportServiceImpl(CardInfoMapper cardInfoMapper, TransInfoMapper transInfoMapper) {
        this.cardInfoMapper = cardInfoMapper;
        this.transInfoMapper = transInfoMapper;
    }

    /**
     * 资金流通 + 盈利结算（调用存储过程 proc_statistics）
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> params = new HashMap<>();
        params.put("circulation", null);
        params.put("profit", null);

        transInfoMapper.callStatistics(params);

        Map<String, Object> result = new HashMap<>();
        result.put("circulation", params.get("circulation"));
        result.put("profit", params.get("profit"));
        return result;
    }

    /**
     * 本周开户
     */
    public List<Map<String, Object>> getWeeklyNewCards() {
        return cardInfoMapper.findWeeklyNewCards();
    }

    /**
     * 本月交易金额最高的卡
     */
    public Map<String, Object> getMonthTopCard() {
        return transInfoMapper.findMonthTopCard();
    }

    /**
     * 挂失客户
     */
    public List<Map<String, Object>> getLostCustomers() {
        return cardInfoMapper.findLostCustomers();
    }

    /**
     * 催款提醒（余额低于200元）
     */
    public List<Map<String, Object>> getLowBalance() {
        return cardInfoMapper.findLowBalance();
    }
}
