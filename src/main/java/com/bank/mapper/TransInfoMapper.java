package com.bank.mapper;

import com.bank.entity.TransInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TransInfoMapper {
    List<TransInfo> findByCardID(String cardID);

    List<TransInfo> findAllWithCustomer();

    int insert(TransInfo transInfo);

    // ---- 查询业务 ----
    Map<String, Object> findMonthTopCard();

    // ---- 存储过程调用 ----
    void callStatistics(Map<String, Object> params);
}
