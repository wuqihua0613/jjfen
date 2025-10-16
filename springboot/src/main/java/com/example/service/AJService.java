package com.example.service;

import com.example.common.Common;
import com.example.entity.AJ;
import com.example.entity.ScoreItem;
import com.example.mapper.AJMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    public PageInfo<AJ> selectPage(Integer pageNum, Integer pageSize, String userSF, String ajZL, String ajBADW, String ajMC, String ajBH, String ajZT, String ajBAR, String ajZB, String ajXB, String ajSLRQKS, String ajSLRQJS) {

        List<AJ> list;
        String sql = selectAJSQLBuild(userSF, ajZL, ajBADW, ajMC, ajBH, ajZT, ajBAR, ajZB, ajXB, ajSLRQKS, ajSLRQJS);
        PageHelper.startPage(pageNum, pageSize);
        list = ajMapper.selectAJBySQL(sql);
        return PageInfo.of(list);


    }

    public String selectAJSQLBuild(String userSF, String ajZL, String ajBADW, String ajMC, String ajBH, String ajZT, String ajBAR, String ajZB, String ajXB, String ajSLRQKS, String ajSLRQJS) {
        String ajPrefix = "";
        String sql = "";

        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }

        sql = "SELECT jf." + ajPrefix + "AJBH AS ajBH,jf." + ajPrefix + "AJMC AS ajMC,jf." + ajPrefix + "AJJF AS ajJF,jf." + ajPrefix + "QF AS ajJFSL,jf." + ajPrefix + "EF AS ajJFXL,zlpf.SUM_V AS ajzlpf,dw.DW_WB AS ajBADW,jf." + ajPrefix + "ZBRY AS ajZBXM,jf." + ajPrefix + "XBRY AS ajXBXM,jf." + ajPrefix + "SLSJ AS ajSLSJ";
        if (ajPrefix.equals("XS")) {
            sql = sql + ",jf." + ajPrefix + "LARQ AS ajLASJ";
        } else if (ajPrefix.equals("XZ")) {
            sql = sql + ",jf." + ajPrefix + "SLSJ AS ajLASJ";
        }
        sql = sql + " FROM " + ajPrefix + "_jf_view AS jf JOIN " + ajPrefix + "_zlpf_view AS zlpf ON jf." + ajPrefix + "AJBH = zlpf." + ajPrefix + "AJBH JOIN sys_dw AS dw ON jf." + ajPrefix + "AJDWDM = dw.DW_DM WHERE ";

        sql = sql + " jf." + ajPrefix + "AJDWDM IN " + Common.UnitListIDToSQLIn(unitService.GetUnitUserCanSee(userSF, 1, 1, 3));
        if (!Objects.equals(ajBADW, "")) {
            sql = sql + " AND jf." + ajPrefix + "AJDWDM IN " + Common.UnitListIDToSQLIn(unitService.GetUnitDown(unitService.selectUnitByID(ajBADW), 3, 1));
        }

        if (!Objects.equals(ajMC, "")) {
            sql = sql + " AND jf." + ajPrefix + "AJMC LIKE '%" + ajMC + "%'";
        }

        if (!Objects.equals(ajBH, "")) {
            sql = sql + " AND jf." + ajPrefix + "AJBH LIKE '%" + ajBH + "%'";
        }

        if (!Objects.equals(ajZT, "")) {
            if (ajPrefix.equals("XS")) {
                if (ajZT.equals("xswla")) {
                    sql = sql + " AND jf." + ajPrefix + "LARQ IS NULL";
                } else if (ajZT.equals("xsyla")) {
                    sql = sql + " AND jf." + ajPrefix + "LARQ IS NOT NULL";
                }
            } else if (ajPrefix.equals("XZ")) {
                if (ajZT.equals("xzwbj")) {
                    sql = sql + " AND jf." + ajPrefix + "JASJ IS NULL";
                } else if (ajZT.equals("xzybj")) {
                    sql = sql + " AND jf." + ajPrefix + "JASJ IS NOT NULL";
                }
            }
        }

        if (!Objects.equals(ajBAR, "")) {
            sql = sql + " AND (jf." + ajPrefix + "ZBRY = '" + ajBAR + "' OR jf." + ajPrefix + "XBRY = '" + ajBAR + "')";
        }

        if (!Objects.equals(ajZB, "")) {
            sql = sql + " AND jf." + ajPrefix + "ZBRY = '" + ajZB + "'";
        }

        if (!Objects.equals(ajXB, "")) {
            sql = sql + " AND jf." + ajPrefix + "XBRY = '" + ajXB + "'";
        }

        if (!Objects.equals(ajSLRQKS, "") && !Objects.equals(ajSLRQJS, "")) {
            sql = sql + " AND jf." + ajPrefix + "SLSJ >= '" + ajSLRQKS + "'";
            sql = sql + " AND jf." + ajPrefix + "SLSJ <= '" + ajSLRQJS + "'";
        }


        sql = sql + " ORDER BY STR_TO_DATE( jf." + ajPrefix + "SLSJ,'%Y-%m-%d') DESC";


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

    public String ajxq(String userSF, String ajZL, String ajBH) {
        List<AJ> list;
        AJ aj;
        String ajPrefix = "";
        String sql = "";
        String strOut = "";


        sql = selectAJSQLBuild(userSF, ajZL, "", "", ajBH, "", "", "", "", "", "");
        list = ajMapper.selectAJBySQL(sql);
        aj = list.getFirst();
        strOut = "一、案件信息\n　　案件名称：" + aj.getAJMC() + "\n　　案件编号：" + aj.getAJBH() + "\n　　办案单位：" + aj.getAJBADW() + "\n　　主办人：" + aj.getAJZBXM() + "　协办人：" + aj.getAJXBXM();
        strOut = strOut + "\n\n二、案件分数情况\n　　1. 案件积分：" + aj.getAJJF().toString() + " 分\n　　2. 积分项目分数：\n　　　　数量分数：" + aj.getAJJFSL() + " 分 × 50%\n　　　　效率分数：" + aj.getAJJFXL() + " 分\n　　　　质量分数：" + aj.getAJZLPF() + " 分";
        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            strOut = strOut + " × 20%（移送起诉后计入积分）";
        } else if (ajZL.equals("1")) {
            strOut = strOut + " × 4%";
        }
        strOut = strOut + "\n\n三、案件具体计分情况";
        Integer numL = 0;
        Integer numS = 0;
        //积分额外计算 一票否决等
        List<ScoreItem> siList = getAJScoreItem(ajZL, ajBH, 4, 0);
        if (siList.size() > 0) {
            numL = numL + 1;
            strOut = strOut +"\n　　"+ numL.toString() + ".积分额外运算情况";
            for (Integer i = 0; i < siList.size(); i++) {
                numS = i + 1;
                strOut = strOut + "\n　　　　(" + numS + ") ";
                if (siList.get(i).getSIValue() == 1 && siList.get(i).getSIItem().indexOf("清零") > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案积分清零";
                } else if (siList.get(i).getSIValue() > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案积分额外增加 " + siList.get(i).getSIValue() + " 分";
                } else if (siList.get(i).getSIValue() < 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案积分额外扣除 " + Math.abs(siList.get(i).getSIValue()) + " 分";
                }
            }
        }
        //数量分数计算
        siList = getAJScoreItem(ajZL, ajBH, 1, 0);
        if (siList.size() > 0) {
            numL = numL + 1;
            strOut = strOut +"\n　　"+ numL.toString() + ".数量分数情况 × 50%";
            for (Integer i = 0; i < siList.size(); i++) {
                numS = i + 1;
                strOut = strOut + "\n　　　　(" + numS + ") ";
                if (siList.get(i).getSIValue() == 1 && siList.get(i).getSIItem().indexOf("清零") > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案数量分清零";
                } else if (siList.get(i).getSIValue() > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案数量分增加 " + siList.get(i).getSIValue() + " 分";
                } else if (siList.get(i).getSIValue() < 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案数量分扣除 " + Math.abs(siList.get(i).getSIValue()) + " 分";
                }
            }
        }
        //效率分数计算
        siList = getAJScoreItem(ajZL, ajBH, 2, 0);
        if (siList.size() > 0) {
            numL = numL + 1;
            strOut = strOut +"\n　　"+ numL.toString() + ".效率分数情况";
            for (Integer i = 0; i < siList.size(); i++) {
                numS = i + 1;
                strOut = strOut + "\n　　　　(" + numS + ") ";
                if (siList.get(i).getSIValue() == 1 && siList.get(i).getSIItem().indexOf("清零") > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案效率分清零";
                } else if (siList.get(i).getSIValue() > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案效率分增加 " + siList.get(i).getSIValue() + " 分";
                } else if (siList.get(i).getSIValue() < 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案效率分扣除 " + Math.abs(siList.get(i).getSIValue()) + " 分";
                }
            }
        }
        //质量分数计算
        siList = getAJScoreItem(ajZL, ajBH, 3, 0);
        if (siList.size() > 0) {
            numL = numL + 1;
            strOut = strOut +"\n　　"+ numL.toString() + ".质量分数情况";

            if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
                strOut = strOut + " × 20%（移送起诉后计入积分）";
            } else if (ajZL.equals("1")) {
                strOut = strOut + " × 4%";
            }
            for (Integer i = 0; i < siList.size(); i++) {
                numS = i + 1;
                strOut = strOut + "\n　　　　(" + numS + ") ";
                if (siList.get(i).getSIValue() == 1 && siList.get(i).getSIItem().indexOf("清零") > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案质量分清零";
                } else if (siList.get(i).getSIValue() > 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案质量分增加 " + siList.get(i).getSIValue() + " 分";
                } else if (siList.get(i).getSIValue() < 0) {
                    strOut = strOut + "因" + siList.get(i).getSIItem() + ",该案质量分扣除 " + Math.abs(siList.get(i).getSIValue()) + " 分";
                }
            }
        }

        return strOut;
    }

    public List<ScoreItem> getAJScoreItem(String ajZL, String ajBH, Integer itemLimit, Integer
            addLimit)//itemLimit 0无 1数量 2效率 3质量 4总积分 addLimit 0无 1加分 2减分
    {
        List<ScoreItem> list = new ArrayList<ScoreItem>();
        String ajPrefix = "";
        String sql = "";
        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }


        sql = "SELECT Z_ITEM AS siItem,SUM(Z_VALUE) AS siValue,Z_DATE AS siDate FROM " + ajPrefix + "_profile_view WHERE ASJBH = '" + ajBH + "'";
        if (itemLimit == 1) {
            sql = sql + " AND " + ajPrefix + "CODE = 'Q'";
        } else if (itemLimit == 2) {
            sql = sql + " AND " + ajPrefix + "CODE = 'E'";
        } else if (itemLimit == 3) {
            sql = sql + " AND " + ajPrefix + "CODE = 'D'";
        } else if (itemLimit == 4) {
            sql = sql + " AND " + ajPrefix + "CODE = 'J'";
        }

        if (addLimit == 1) {
            sql = sql + "AND Z_VALUE >'0'";
        } else if (addLimit == 2) {
            sql = sql + "AND Z_VALUE <'0'";
        }

        sql = sql + "GROUP BY siItem,Z_DATE ORDER BY siValue DESC";
        list = ajMapper.selectScoreItemBySQL(sql);

        return (list);
    }
}
