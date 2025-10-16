package com.example.mapper;

import com.example.entity.Unit;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
public interface UnitMapper

{

    @Select("select DW_DM AS unitID,DW_WB AS unitName,DW_BA AS unitBA,DW_DJ AS unitLevel,DW_SJ AS unitSJ,DW_PATH AS unitPath from sys_dw where DW_DM = #{unitID}")
    Unit SelectUnitByID(String unitID);

    @Select("select DW_DM AS unitID,DW_WB AS unitName,DW_BA AS unitBA,DW_DJ AS unitLevel,DW_SJ AS unitSJ,DW_PATH AS unitPath from sys_dw where DW_PATH LIKE CONCAT('%', #{unitID},'%') AND (DW_SJ = #{unitID} OR DW_DM = #{unitID})")
    Unit SelectUnitByPathWith(String unitID);//取路径中包含某单位的单位列表

    @Select("${sql}")
    List<Unit> SelectUnitBySQL(String sql);//通过SQL语句取单位列表

    @Update("${sql}") void UpdateUnitBySQL(String sql);
    @Insert("${sql}") void InsertUnitBySQL(String sql);//创建临时表时用这个
}
