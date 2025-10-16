package com.example.service;

import com.example.common.Common;
import com.example.entity.Risk;
import com.example.mapper.RiskMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 课程信息业务层处理
 */
@Service
public class RiskService {

    @Resource
    private RiskMapper riskMapper;
    @Resource
    private UnitService unitService;
    public PageInfo<Risk> selectPage(Integer pageNum, Integer pageSize, String ajZL, String ajBADW, String ajMC, String ajBH, String ajBAR, String ajZB, String ajXB) {

        List<Risk> list;
        String sql = selectRiskSQLBuild(ajZL, ajBADW, ajMC, ajBH, ajBAR, ajZB, ajXB);
        PageHelper.startPage(pageNum, pageSize);
        list = riskMapper.selectRiskBySQL(sql);
        return PageInfo.of(list);


    }

    public String selectRiskSQLBuild(String ajZL, String ajBADW, String ajMC, String ajBH, String ajBAR, String ajZB, String ajXB) {
        String ajPrefix = "";
        String sql = "";

        if (ajZL.equals("0") || ajZL.equals("刑事案件")) {
            ajPrefix = "XS";
        } else if (ajZL.equals("1")) {
            ajPrefix = "XZ";
        }


        sql = "SELECT risk." + ajPrefix + "AJBH AS ajBH,risk." + ajPrefix + "AJMC AS ajMC,risk.RISK_VALUE AS ajRiskDay,risk.RISK_ITEM AS ajRisk,dw.DW_WB AS ajBADW,risk." + ajPrefix + "ZBRY AS ajZBXM,risk." + ajPrefix + "XBRY AS ajXBXM FROM " + ajPrefix + "_risk_view AS risk  JOIN sys_dw AS dw ON dw.DW_DM=risk." + ajPrefix + "AJDWDM WHERE ";

        sql = sql + "risk." + ajPrefix + "AJDWDM IN " + Common.UnitListIDToSQLIn(unitService.GetUnitDown(unitService.selectUnitByID(ajBADW), 3, 1));

        if (!Objects.equals(ajMC, "")) {
            sql = sql + " AND risk." + ajPrefix + "AJMC LIKE '%" + ajMC + "%'";
        }

        if (!Objects.equals(ajBH, "")) {
            sql = sql + " AND risk." + ajPrefix + "AJBH LIKE '%" + ajBH + "%'";
        }


        if (!Objects.equals(ajBAR, "")) {
            sql = sql + " AND (risk." + ajPrefix + "ZBRY = '" + ajBAR + "' OR risk." + ajPrefix + "XBRY = '" + ajBAR + "')";
        }

        if (!Objects.equals(ajZB, "")) {
            sql = sql + " AND risk." + ajPrefix + "ZBRY = '" + ajZB + "'";
        }

        if (!Objects.equals(ajXB, "")) {
            sql = sql + " AND risk." + ajPrefix + "XBRY = '" + ajXB + "'";
        }


        sql = sql + " ORDER BY CAST(risk.RISK_VALUE AS UNSIGNED) ASC";


        return sql;
    }


}
