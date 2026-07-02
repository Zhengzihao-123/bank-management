package com.bank.entity;

import java.math.BigDecimal;

/**
 * 客户实体
 */
public class Customer {
    private Integer customerID;
    private String  customerName;
    private String  pid;        // 身份证号（18位）
    private String  telephone;
    private String  address;

    public Integer getCustomerID() { return customerID; }
    public void setCustomerID(Integer customerID) { this.customerID = customerID; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getPid() { return pid; }
    public void setPid(String pid) { this.pid = pid; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return "Customer{" +
                "customerID=" + customerID +
                ", customerName='" + customerName + '\'' +
                ", pid='" + pid + '\'' +
                '}';
    }
}
