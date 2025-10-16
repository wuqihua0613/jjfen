package com.example.mapper;

import com.example.entity.Risk;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface RiskMapper {

    @Select("${sql}")
    List<Risk> selectRiskBySQL(String sql);//通过SQL语句取单位列表
}
