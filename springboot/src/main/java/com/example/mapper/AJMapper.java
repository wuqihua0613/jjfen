package com.example.mapper;

import com.example.entity.AJ;
import com.example.entity.ScoreItem;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface AJMapper {
    void insert(AJ aj);

    @Select("select course.*, college.name as collegeName, teacher.name as teacherName from course " +
            "left join college on course.college_id = college.id " +
            "left join teacher on course.teacher_id = teacher.id")
    List<AJ> selectAll();

    @Select("select course.*, college.name as collegeName, teacher.name as teacherName from course " +
            "left join college on course.college_id = college.id " +
            "left join teacher on course.teacher_id = teacher.id " +
            "where course.name like concat('%', #{name}, '%')")
    List<AJ> selectByName(String name);

    void updateById(AJ course);

    @Delete("delete from course where id = #{id}")
    void deleteById(Integer id);

    @Select("select course.*, college.name as collegeName, teacher.name as teacherName from course " +
            "left join college on course.college_id = college.id " +
            "left join teacher on course.teacher_id = teacher.id " +
            "where course.name like concat('%', #{name}, '%') and teacher_id = #{teacherId}")
    List<AJ> selectByNameAndTeacherId(@Param("name") String name, @Param("teacherId") Integer teacherId);

    @Select("select course.*, college.name as collegeName, teacher.name as teacherName from course " +
            "left join college on course.college_id = college.id " +
            "left join teacher on course.teacher_id = teacher.id " +
            "where teacher_id = #{teacherId}")
    List<AJ> selectAllByTeacherId(Integer teacherId);

    @Select("select * from course where id = #{id}")
    AJ selectById(Integer courseId);

    @Select("${sql}")
    List<AJ> selectAJBySQL(String sql);//通过SQL语句取案件列表

    @Select("${sql}")
    List<ScoreItem> selectScoreItemBySQL(String sql);//通过SQL语句取加分项目列表
}
