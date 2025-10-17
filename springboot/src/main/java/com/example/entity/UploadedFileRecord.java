package com.example.entity;

import java.time.LocalDateTime;

/**
 * 上传文件存储记录
 */
public class UploadedFileRecord {

    private Long id;
    private String xyrxm;
    private String hjdz;
    private LocalDateTime cfsj;
    private Long badw;
    private Integer zrpcs;
    private String badwdm;
    private String qzcslx;
    private String qzcsdm;
    private LocalDateTime jlsj;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getXyrxm() {
        return xyrxm;
    }

    public void setXyrxm(String xyrxm) {
        this.xyrxm = xyrxm;
    }

    public String getHjdz() {
        return hjdz;
    }

    public void setHjdz(String hjdz) {
        this.hjdz = hjdz;
    }

    public LocalDateTime getCfsj() {
        return cfsj;
    }

    public void setCfsj(LocalDateTime cfsj) {
        this.cfsj = cfsj;
    }

    public Long getBadw() {
        return badw;
    }

    public void setBadw(Long badw) {
        this.badw = badw;
    }

    public Integer getZrpcs() {
        return zrpcs;
    }

    public void setZrpcs(Integer zrpcs) {
        this.zrpcs = zrpcs;
    }

    public String getBadwdm() {
        return badwdm;
    }

    public void setBadwdm(String badwdm) {
        this.badwdm = badwdm;
    }

    public String getQzcslx() {
        return qzcslx;
    }

    public void setQzcslx(String qzcslx) {
        this.qzcslx = qzcslx;
    }

    public String getQzcsdm() {
        return qzcsdm;
    }

    public void setQzcsdm(String qzcsdm) {
        this.qzcsdm = qzcsdm;
    }

    public LocalDateTime getJlsj() {
        return jlsj;
    }

    public void setJlsj(LocalDateTime jlsj) {
        this.jlsj = jlsj;
    }
}
