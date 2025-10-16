package com.example.mapper;

import com.example.entity.Notice;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface NoticeMapper {
    void insert(Notice notice);

    @Select("SELECT sys_gb.GB_ID AS id,sys_dw.DW_WB AS sender,sys_gb.GB_NR AS content ,sys_gb.GB_TIME AS time FROM sys_gb JOIN sys_dw ON sys_gb.GB_FROM=sys_dw.DW_DM WHERE(sys_gb.GB_TO = #{dw1} OR sys_gb.GB_TO = #{dw2} OR sys_gb.GB_TO = #{dw3} OR sys_gb.GB_TO = #{user}) AND DATE_ADD(STR_TO_DATE(sys_gb.GB_TIME,'%Y-%m-%d'),INTERVAL CAST(sys_gb.GB_DAY AS UNSIGNED) DAY) >= CURDATE()")
    List<Notice> selectAll(String dw1,String dw2,String dw3,String user);

    @Select("select * from sys_gb where GB_TO like concat('%', #{title}, '%')")
    List<Notice> selectByTitle(String title);

    void updateById(Notice notice);

    @Delete("delete from sys_gb where GB_TO = #{id}")
    void deleteById(Integer id);
}
