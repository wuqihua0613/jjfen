package com.example.entity;

/**
 * 用户
*/
public class User extends Account {

    private String userSF;
    private String userPassword;
    private String userName;
    private String userDW1;
    private String userDW2;
    private String userDW3;
    private String userDW3Name;
    private String userRole;
    private float userScore;
    private Integer userRanking;

    @Override
    public String getUserSF() {
        return userSF;
    }

    @Override
    public void setUserSF(String userSF) {
        this.userSF = userSF;
    }

    public String getUserPassword() {
        return userPassword;
    }


    public void setUserMM(String userMM) {
        this.userPassword = userMM;
    }


    public String getUserName() {
        return userName;
    }


    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getUserDW1() {
        return userDW1;
    }


    public void setUserDW1(String userDW1) {
        this.userDW1 = userDW1;
    }
    public String getUserDW2() {
        return userDW2;
    }


    public void setUserDW2(String userDW2) {
        this.userDW2 = userDW2;
    }

    public String getUserDW3() {
        return userDW3;
    }


    public void setUserDW3(String userDW3) {
        this.userDW3 = userDW3;
    }

    public String getUserDW3Name() {
        return userDW3Name;
    }


    public void setUserDW3Name(String userDW3Name) {
        this.userDW3Name = userDW3Name;
    }
    public String getUserRole() {
        return userRole;
    }


    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public float getUserScore() {
        return userScore;
    }


    public void setUserScore(float userScore) {
        this.userScore = userScore;
    }

    public Integer getUserRanking() {
        return userRanking;
    }

    public void setUserRanking(Integer userRanking) {
        this.userRanking = userRanking;
    }
/*
    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public void setUsername(String username) {
        this.username = username;
    }



    @Override
    public String getRole() {
        return role;
    }

    @Override
    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String getAvatar() {
        return avatar;
    }

    @Override
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getCollegeId() {
        return collegeId;
    }

    public void setCollegeId(Integer collegeId) {
        this.collegeId = collegeId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }*/
}