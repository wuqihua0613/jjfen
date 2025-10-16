package com.example.mapper;

import com.example.entity.Unit;
import com.example.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface UserMapper {
    void insert(User user);

    @Select("select * from sys_zh where ZH_XM = #{username}")
    User selectByUsername(String username);

   /* @Select("select student.*, college.name as collegeName from student left join college on student.college_id = college.id")
    List<User> selectAll();

    @Select("select student.*, college.name as collegeName from student " +
            "left join college on student.college_id = college.id " +
            "where student.name like concat('%', #{name}, '%')")
    List<User> selectByName(String name);

    void updateById(User user);

    @Delete("delete from student where id = #{id}")
    void deleteById(Integer id);

    @Select("select student.*, college.name as collegeName from student " +
            "left join college on student.college_id = college.id " +
            "where student.id = #{id}")
    User selectById(Integer id);*/

    @Select("SELECT sys_zh.ZH_SF AS userSF,sys_zh.ZH_MM AS userPassword,sys_zh.ZH_XM AS userName,sys_zh.ZH_DW_1 AS userDW1,sys_zh.ZH_DW_2 AS userDW2,sys_zh.ZH_DW_3 AS userDW3,sys_dw.DW_WB AS userDW3Name,sys_zh.ZH_QX AS userRole from sys_zh JOIN sys_dw ON sys_zh.ZH_DW_3=sys_dw.DW_DM where sys_zh.ZH_SF = #{sf}")
    User selectByUserSF(String sf);

    @Select("select ZH_DW_3 from sys_zh where ZH_SF = #{sf}")
    String userDW3ByUserSF(String sf);


    @Insert("INSERT INTO sys_login (LOGIN_ID,LOGIN_TIME,LOGIN_IP,LOGIN_VER) VALUES (#{sf},NOW(),#{ip},'Lite')")
    void loginWriteIn(String sf, String ip);

    @Select("${sql}")
    List<User> SelectUserBySQL(String sql);//通过SQL语句取人员列表

    @Update("${sql}")
    void UpdateBySQL(String sql);//创建临时表时用这个

    @Insert("${sql}")
    void InsertBySQL(String sql);//创建临时表时用这个
}
