package com.bank.entity;

import java.util.Date;

/**
 * 交易记录实体
 */
public class TransInfo {
    private Date   tradeDate;   // 交易日期（复合主键）
    private String cardID;      // 银行卡号（复合主键）
    private String tradeType;   // 交易类型：存入/支取
    private Double tradeMoney;  // 交易金额
    private String machine;     // 终端机编号
    private String remark;      // 备注

    // 关联字段
    private String customerName;

    public Date getTradeDate() { return tradeDate; }
    public void setTradeDate(Date tradeDate) { this.tradeDate = tradeDate; }

    public String getCardID() { return cardID; }
    public void setCardID(String cardID) { this.cardID = cardID; }

    public String getTradeType() { return tradeType; }
    public void setTradeType(String tradeType) { this.tradeType = tradeType; }

    public Double getTradeMoney() { return tradeMoney; }
    public void setTradeMoney(Double tradeMoney) { this.tradeMoney = tradeMoney; }

    public String getMachine() { return machine; }
    public void setMachine(String machine) { this.machine = machine; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    @Override
    public String toString() {
        return "TransInfo{" +
                "tradeDate=" + tradeDate +
                ", cardID='" + cardID + '\'' +
                ", tradeType='" + tradeType + '\'' +
                ", tradeMoney=" + tradeMoney +
                '}';
    }
}
