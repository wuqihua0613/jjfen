package com.example.entity;

import java.util.Date;

public class ScoreItem {

    private String siItem;
    private Float siValue;
    private Date siDate;


    public String getSIItem() {
        return siItem;
    }
    public void setSIItem(String siItem) {
        this.siItem = siItem;
    }

    public Float getSIValue() {
        return siValue;
    }
    public void setSIValue(Float siValue) {
        this.siValue = siValue;
    }

    public Date getSIDate() {
        return siDate;
    }
    public void setSIDate(Date siDate) {
        this.siDate = siDate;
    }
}
