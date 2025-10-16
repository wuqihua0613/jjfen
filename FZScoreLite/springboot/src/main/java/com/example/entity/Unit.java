package com.example.entity;

public class Unit {

    private String unitID;
    private String unitName;
    private Integer unitBA;
    private Integer unitLevel;
    private String unitSJ;
    private String unitPath;

    public String getUnitId() {
        return unitID;
    }
    public void setUnitId(String unitID) {
        this.unitID = unitID;
    }

    public String getUnitName() {
        return unitName;
    }
    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public Integer getUnitBA() {
        return unitBA;
    }
    public void setUnitBA(Integer unitBA) {
        this.unitBA = unitBA;
    }

    public Integer getUnitLevel() {return unitLevel; }
    public void setUnitLevel(Integer unitLevel) {this.unitLevel = unitLevel;}

    public String getUnitSJ() {
        return unitSJ;
    }
    public void setUnitSJ(String unitSJ) {
        this.unitSJ = unitSJ;
    }

    public String getUnitPath() {
        return unitPath;
    }
    public void setUnitPath(String unitPath) {
        this.unitPath = unitPath;
    }
}
