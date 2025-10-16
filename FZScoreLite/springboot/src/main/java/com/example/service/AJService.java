package com.example.service;

import com.example.common.Common;
import com.example.entity.AJ;
import com.example.mapper.AJMapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 课程信息业务层处理
 */
@Service
public class AJService {

    @Resource
    private AJMapper ajMapper;
    @Resource
    private UnitService unitService;
  /*  public void add(Course course) {
        course.setAlreadyNum(0);
        courseMapper.insert(course);
    }*/

    /*  public PageInfo<AJ> selectPage(AJ aj, Integer pageNum, Integer pageSize) {
          List<AJ> list;
          PageHelper.startPage(pageNum, pageSize);
          if (ObjectUtil.isNotEmpty(course.getTeacherId())) {
              Integer teacherId = course.getTeacherId();
              // 表示当前登录的是教师这个角色
              if (ObjectUtil.isNotEmpty(course.getName())) {
                  list = courseMapper.selectByNameAndTeacherId(course.getName(), teacherId);
              } else {
                  list = courseMapper.selectAllByTeacherId(teacherId);
              }
          } else {
              if (ObjectUtil.isNotEmpty(course.getName())) {
                  list = courseMapper.selectByName(course.getName());
              } else {
                  list = courseMapper.selectAll();
              }
          }
          return PageInfo.of(list);
      }*/
    public PageInfo<AJ> selectPage(Integer pageNum, Integer pageSize, String ajZL, String scoreMethod, String ajDWDM) {

      /*  List<AJ> list;

        PageHelper.startPage(pageNum, pageSize);
        list = ajMapper.selectAJBySQL(selectAJSQLBuild(ajZL, scoreMethod, ajDWDM));

        return PageInfo.of(list);*/

  List<AJ> list;
        Page<AJ> page = PageHelper.startPage(pageNum, pageSize);
        list = ajMapper.selectAJBySQL(selectAJSQLBuild(ajZL, scoreMethod, ajDWDM));
        Integer total = list.size();
        page.setTotal(total);
        Integer startIndex = (pageNum - 1) * pageSize;
        Integer endIndex = Math.min(startIndex + pageSize, total);
        page.addAll(list.subList(startIndex, endIndex));
        PageInfo<AJ> pageInfo = new PageInfo<AJ>(page);
        return pageInfo;


    }

    public String selectAJSQLBuild(String ajZL, String scoreMethod, String ajDWDM) {
        String ajPrefix = "";
        String sql = "";

        if (ajZL.equals("0")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }

        if (scoreMethod.equals("0")) {
            sql = "SELECT " + ajPrefix + "AJBH AS ajBH,"+ ajPrefix + "AJMC AS ajMC" + " FROM " + ajPrefix + "_jf_view WHERE ";
        } else if (scoreMethod.equals("1")) {
            sql = "SELECT * FROM " + ajPrefix + "_zlpf_view WHERE ";
        } else if (scoreMethod.equals("2")) {
            sql = "SELECT * FROM " + ajPrefix + "_risk_view WHERE ";
        }
        sql = sql + ajPrefix + "AJDWDM IN " + Common.UnitListIDToSQLIn(unitService.GetUnitDown(unitService.SelectUnitByID(ajDWDM), 3, 1));

        return sql;
    }

    public void updateById(AJ course) {
        ajMapper.updateById(course);
    }

  /* public void deleteById(Integer id) {
        courseMapper.deleteById(id);
    }*/

    public List<AJ> selectAll() {
        return ajMapper.selectAll();
    }
}
