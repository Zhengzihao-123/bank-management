package com.bank.mapper;

import com.bank.entity.CardInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface CardInfoMapper {
    // ---- 普通查询 ----
    CardInfo findByCardID(@Param("cardID") String cardID);

    List<CardInfo> findAllWithCustomer();

    // ---- 开户 ----
    int insert(CardInfo cardInfo);

    // ---- 业务操作 ----
    int updatePassword(@Param("cardID") String cardID, @Param("password") String password);

    int updateReportLoss(@Param("cardID") String cardID, @Param("isReportLoss") String isReportLoss);

    // ---- 查询业务 ----
    List<Map<String, Object>> findWeeklyNewCards();

    List<Map<String, Object>> findLostCustomers();

    List<Map<String, Object>> findLowBalance();

    // ---- 存储过程调用 ----
    void callDepositWithdraw(Map<String, Object> params);

    void callTransfer(Map<String, Object> params);

    void callGenerateCardID(Map<String, Object> params);
}
