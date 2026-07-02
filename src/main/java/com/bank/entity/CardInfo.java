package com.bank.entity;

import java.util.Date;

/**
 * 银行卡实体
 */
public class CardInfo {
    private String  cardID;       // 卡号
    private String  curID;        // 货币种类
    private Integer savingID;     // 存款类型编号
    private Date    openDate;     // 开户日期
    private Double  openMoney;    // 开户金额
    private Double  balance;      // 当前余额
    private String  password;     // 密码（6位数字）
    private String  isReportLoss; // 是否挂失（是/否）
    private Integer customerID;   // 客户编号

    // 关联字段（非数据库直接映射）
    private String customerName;
    private String savingName;

    public String getCardID() { return cardID; }
    public void setCardID(String cardID) { this.cardID = cardID; }

    public String getCurID() { return curID; }
    public void setCurID(String curID) { this.curID = curID; }

    public Integer getSavingID() { return savingID; }
    public void setSavingID(Integer savingID) { this.savingID = savingID; }

    public Date getOpenDate() { return openDate; }
    public void setOpenDate(Date openDate) { this.openDate = openDate; }

    public Double getOpenMoney() { return openMoney; }
    public void setOpenMoney(Double openMoney) { this.openMoney = openMoney; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getIsReportLoss() { return isReportLoss; }
    public void setIsReportLoss(String isReportLoss) { this.isReportLoss = isReportLoss; }

    public Integer getCustomerID() { return customerID; }
    public void setCustomerID(Integer customerID) { this.customerID = customerID; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getSavingName() { return savingName; }
    public void setSavingName(String savingName) { this.savingName = savingName; }

    @Override
    public String toString() {
        return "CardInfo{" +
                "cardID='" + cardID + '\'' +
                ", balance=" + balance +
                ", isReportLoss='" + isReportLoss + '\'' +
                '}';
    }
}
