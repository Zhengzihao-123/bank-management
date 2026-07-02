package com.bank.entity;

/**
 * 存款类型实体
 */
public class SavingType {
    private Integer savingID;
    private String  savingName;
    private String  descript;

    public Integer getSavingID() { return savingID; }
    public void setSavingID(Integer savingID) { this.savingID = savingID; }

    public String getSavingName() { return savingName; }
    public void setSavingName(String savingName) { this.savingName = savingName; }

    public String getDescript() { return descript; }
    public void setDescript(String descript) { this.descript = descript; }

    @Override
    public String toString() {
        return "SavingType{" +
                "savingID=" + savingID +
                ", savingName='" + savingName + '\'' +
                '}';
    }
}
