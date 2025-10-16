package com.example.service;

import com.example.entity.Unit;
import com.example.entity.User;
import com.example.mapper.UnitMapper;
import com.example.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.common.Common.UnitListSFToSQLInsert;
import static com.example.common.Common.UserListSFToSQLInsert;


/**
 * 用户信息业务层处理
 */
@Service
public class PMService {

    @Resource
    private UnitMapper unitMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private UnitService unitService;

    public PageInfo<User> UnitUserBARankingList(Unit unit, User user, String ajZL, String sjjz,String startTime, String endTime, Integer pageNum, Integer pageSize)//单位，登录用户
    {
        String ajPrefix = "";
        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }
        List<User> userList ;
        String userSF = user.getUserSF();
        String sql = "DROP TEMPORARY TABLE IF EXISTS tmp_" + userSF;
        userMapper.UpdateBySQL(sql);
        sql = "CREATE TEMPORARY TABLE IF NOT EXISTS tmp_" + userSF + " (NAME VARCHAR(255))";
        userMapper.UpdateBySQL(sql);
        sql = "INSERT INTO tmp_" + userSF + " (NAME) VALUES" + UserListSFToSQLInsert(unitService.GetUnitUser(unit, 1));
        userMapper.InsertBySQL(sql);
        if (sjjz.equals("ajsl")) {
            sql = "SELECT p.NAME AS userSF,sys_zh.ZH_XM AS userName,sys_dw.DW_WB AS userDW3Name, COALESCE ( ROUND( SUM( CASE WHEN v." + ajPrefix + "ZBSF = p. NAME THEN v." + ajPrefix + "AJJF * 0.7 WHEN v." + ajPrefix + "XBSF = p. NAME THEN v." + ajPrefix + "AJJF * 0.3 ELSE 0 END ), 2 ), 0 ) AS userScore, RANK () OVER ( ORDER BY COALESCE ( ROUND( SUM( CASE WHEN v." + ajPrefix + "ZBSF = p. NAME THEN v." + ajPrefix + "AJJF * 0.7 WHEN v." + ajPrefix + "XBSF = p. NAME THEN v." + ajPrefix + "AJJF * 0.3 ELSE 0 END ), 2 ), 0 ) DESC ) AS userRanking FROM tmp_" + userSF + " p LEFT JOIN " + ajPrefix + "_jf_view AS v ON ( v." + ajPrefix + "ZBSF = p. NAME OR v." + ajPrefix + "XBSF = p.NAME ) AND v." + ajPrefix + "SLSJ BETWEEN '" + startTime + "' AND '" + endTime + "' JOIN sys_zh ON p.NAME=sys_zh.ZH_SF JOIN sys_dw ON sys_zh.ZH_DW_3=sys_dw.DW_DM GROUP BY userSF,userName,userDW3Name ORDER BY userRanking, userSF ";
        }else{
            sql="SELECT p.NAME AS userSF,sys_zh.ZH_XM AS userName,sys_dw.DW_WB AS userDW3Name, COALESCE (ROUND(SUM(v.S_VALUE), 2), 0) AS userScore, RANK () OVER ( ORDER BY COALESCE (ROUND(SUM(v.S_VALUE), 2), 0) DESC ) AS userRanking FROM tmp_" + userSF + " p LEFT JOIN " + ajPrefix + "_personal_ms_view AS v ON (v." + ajPrefix + "ZBSF = p. NAME) AND (v.Y_DATE > YEAR('" + startTime + "') OR (v.Y_DATE = YEAR('" + startTime +"') AND M_DATE >= MONTH('" + startTime + "'))) AND (v.Y_DATE < YEAR('" + endTime + "') OR (v.Y_DATE = YEAR('" + endTime + "') AND M_DATE <= MONTH('" + endTime + "'))) JOIN sys_zh ON p.NAME=sys_zh.ZH_SF JOIN sys_dw ON sys_zh.ZH_DW_3=sys_dw.DW_DM GROUP BY userSF,userName,userDW3Name ORDER BY userRanking, userSF";
        }

        PageHelper.startPage(pageNum, pageSize);
        userList = userMapper.SelectUserBySQL(sql);

        return PageInfo.of(userList);
    }

    public PageInfo<Unit> UnitUnitBARankingList(String pmsf,Unit unit, User user, String ajZL, String startTime, String endTime, Integer pageNum, Integer pageSize)//单位，登录用户
    {
        String ajPrefix = "";
        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }
        List<Unit> unitList ;
        String userSF = user.getUserSF();
        String sql = "DROP TEMPORARY TABLE IF EXISTS tmp_" + userSF;
        unitMapper.UpdateUnitBySQL(sql);
        sql = "CREATE TEMPORARY TABLE IF NOT EXISTS tmp_" + userSF + " (NAME VARCHAR(255)) ";
        unitMapper.UpdateUnitBySQL(sql);
        if(pmsf.equals("0")){
            sql = "INSERT INTO tmp_" + userSF + " (NAME) VALUES" + UnitListSFToSQLInsert(unitService.GetUnitDown(unit, 3,1));
        }else if(pmsf.equals("1")){
            sql = "INSERT INTO tmp_" + userSF + " (NAME) VALUES" + UnitListSFToSQLInsert(unitService.GetUnitDown(unit, 2,1));
        }

        unitMapper.InsertUnitBySQL(sql);

        sql="SELECT u. NAME AS P_ID,sys_dw.DW_WB AS unitName, COALESCE (ROUND(SUM(v." + ajPrefix + "AJJF)/d2.DW_BARS , 2), 0) AS unitScore, RANK () OVER ( ORDER BY COALESCE (ROUND(SUM(v." + ajPrefix + "AJJF)/d2.DW_BARS, 2), 0) DESC ) AS unitRanking FROM tmp_" + userSF + " u JOIN sys_dw d2 ON u. NAME = d2.DW_DM JOIN sys_dw d ON d.DW_PATH LIKE CONCAT('%', d2.DW_DM, '%') LEFT JOIN " + ajPrefix + "_jf_view v ON v." + ajPrefix + "AJDWDM = d.DW_DM AND v." + ajPrefix + "SLSJ BETWEEN '" + startTime + "' AND '" + endTime + "' JOIN sys_dw ON sys_dw.DW_DM=u. NAME GROUP BY u.name,d2.DW_BARS,unitName ORDER BY unitRanking, P_ID";
        PageHelper.startPage(pageNum, pageSize);
        unitList = unitMapper.SelectUnitBySQL(sql);

        return PageInfo.of(unitList);
    }

    public PageInfo<User> UnitFZYRankingList(Unit unit, User user, String ajZL, String startTime, String endTime, Integer pageNum, Integer pageSize)//单位，登录用户
    {
        String ajPrefix = "";
        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }
        List<User> userList ;
        String userSF = user.getUserSF();
        String sql = "DROP TEMPORARY TABLE IF EXISTS tmp_" + userSF;
        userMapper.UpdateBySQL(sql);
        sql = "CREATE TEMPORARY TABLE IF NOT EXISTS tmp_" + userSF + " (NAME VARCHAR(255))";
        userMapper.UpdateBySQL(sql);
        sql = "INSERT INTO tmp_" + userSF + " (NAME) VALUES" + UserListSFToSQLInsert(unitService.GetUnitFZY(unit));
        userMapper.InsertBySQL(sql);


        sql="WITH fzy_base AS ( SELECT p. NAME AS FZY_SF, f.FZY_DW_3 FROM tmp_" + userSF + " p INNER JOIN fzy_view f ON p. NAME = f.FZY_SF ), unit_jf AS ( SELECT jf." + ajPrefix + "AJDWDM AS DW_DM, COALESCE ( ROUND( SUM(jf." + ajPrefix +"AJJF) / 1, 2 ), 0 ) AS unit_score FROM " + ajPrefix + "_jf_view jf JOIN sys_dw dw ON jf." + ajPrefix + "AJDWDM = dw.DW_DM WHERE jf." + ajPrefix + "SLSJ BETWEEN '" + startTime +"' AND '" + endTime + "' GROUP BY jf." + ajPrefix + "AJDWDM ), unit_quality AS ( SELECT " + ajPrefix + "AJDWDM AS DW_DM, COALESCE (ROUND(AVG(SUM_V), 2), 100) AS avg_score FROM " + ajPrefix + "_zlpf_view GROUP BY " + ajPrefix + "AJDWDM ) SELECT b.FZY_SF AS P_ID, ROUND( COALESCE (j.unit_score, 0) / GREATEST( 101 - COALESCE (q.avg_score, 100), 1 ), 2 ) AS userScore, RANK () OVER ( ORDER BY ( ROUND( COALESCE (j.unit_score, 0) / GREATEST( 101 - COALESCE (q.avg_score, 100), 1 ), 2 ) ) DESC ) AS userRanking,sys_zh.ZH_XM AS userName,sys_dw.DW_WB AS userDW3Name  FROM fzy_base b LEFT JOIN unit_jf j ON b.FZY_DW_3 = j.DW_DM LEFT JOIN unit_quality q ON b.FZY_DW_3 = q.DW_DM JOIN sys_zh ON sys_zh.ZH_SF=b.FZY_SF JOIN sys_dw ON sys_dw.DW_DM=b.FZY_DW_3 ORDER BY userScore DESC";

        PageHelper.startPage(pageNum, pageSize);
        userList = userMapper.SelectUserBySQL(sql);

        return PageInfo.of(userList);
    }


}
