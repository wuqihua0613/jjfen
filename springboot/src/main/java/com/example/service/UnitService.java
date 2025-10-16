package com.example.service;

import com.example.entity.Unit;
import com.example.entity.User;

import com.example.mapper.UnitMapper;
import com.example.mapper.UserMapper;
import jakarta.annotation.Resource;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.example.common.Common.UnitListIDToSQLIn;


/**
 * 用户信息业务层处理
 */
@Service
public class UnitService {

    @Resource
    private UnitMapper unitMapper;
    @Resource
    private UserMapper userMapper;

   /* public void add(User user) {
       // 做一些逻辑处理
        User dbStudent = userMapper.selectByUsername(user.getUsername());
        if (ObjectUtil.isNotEmpty(dbStudent)) {
            throw new CustomException("用户名已存在");
        }
        if (ObjectUtil.isEmpty(user.getPassword())) {
            user.setPassword("111111");
        }
        if (ObjectUtil.isEmpty(user.getName())) {
            user.setName(user.getUsername());
        }
        // user.setRole("User");
        //user.setScore(0);

        userMapper.insert(user);
    }*/

   /* public PageInfo<User> selectPage(User user, Integer pageNum, Integer pageSize) {
        List<User> list;
        PageHelper.startPage(pageNum, pageSize);
        if (ObjectUtil.isNotEmpty(user.getName())) {
            list = userMapper.selectByName(user.getName());
        } else {
            list = userMapper.selectAll();
        }
        return PageInfo.of(list);
    }

    public void updateById(User user) {
        userMapper.updateById(user);
    }

    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }
*/

    /**
     * 登录
     */
   /* public User login(Account account) {
        User dbUser = userMapper.selectByUserSF(account.getUserSF());
        if (ObjectUtil.isNull(dbUser)) {
            throw new CustomException("用户不存在");
        }

        if (!(account.getUserMM().equals(dbUser.getUserPassword()))) {
            throw new CustomException("密码错误");
        }
        return dbUser;
    }*/

    /**
     * 注册
     */
   /* public void register(Account account) {
        User user = new User();
        //  user.setUsername(account.getUsername());
        user.setPassword(account.getUserMM());
        add(user);
    }*/

    /*
     * 修改密码
     */
  /*  public void updatePassword(Account account) {
        User dbUser = userMapper.selectByUsername(account.getUsername());
        if (ObjectUtil.isNull(dbUser)) {
            throw new CustomException("用户不存在");
        }
        if (!account.getPassword().equals(dbUser.getPassword())) {
            throw new CustomException("原密码错误");
        }
        dbUser.setPassword(account.getNewPassword());
        userMapper.updateById(dbUser);
    }
*/
    public Unit selectUnitByID(String id) {
        return unitMapper.SelectUnitByID(id);
    }

    public List<Unit> GetUnitCanSee(String userRole, String userDW1, String userDW2, String userDW3, Integer needBA, Integer needQX, Integer needLevel)//取单位下级单位
    {
        List<Unit> unitList = new ArrayList<Unit>();
        if (needQX == 1) {//考虑权限范围
            if (userRole.contains("所")) {
                unitList.add(selectUnitByID(userDW3));
            } else if (userRole.contains("分")) {
                unitList.add(selectUnitByID(userDW2));
                unitList.add(selectUnitByID(userDW3));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW2), 3, needBA));
            } else if (userRole.contains("市")) {
                unitList.add(selectUnitByID(userDW1));
                unitList.add(selectUnitByID(userDW2));
                unitList.add(selectUnitByID(userDW3));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 2, needBA));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 3, needBA));
            }
        } else {
            if (needLevel == 2) {
                unitList.add(selectUnitByID(userDW1));
                unitList.add(selectUnitByID(userDW2));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 2, needBA));

            } else if (needLevel == 3) {
                unitList.add(selectUnitByID(userDW1));
                unitList.add(selectUnitByID(userDW2));
                unitList.add(selectUnitByID(userDW3));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 2, needBA));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 3, needBA));
            } else {
                unitList.add(selectUnitByID(userDW1));
                unitList.add(selectUnitByID(userDW2));
                unitList.add(selectUnitByID(userDW3));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 2, needBA));
                unitList.addAll(GetUnitDown(selectUnitByID(userDW1), 3, needBA));
            }


        }

        return unitList;
    }
    public List<Unit> GetUnitUserCanSee(String userSF, Integer needBA, Integer needQX, Integer needLevel)//取用户可见单位
    {
        User user=userMapper.selectByUserSF(userSF);


        List<Unit> unitList = new ArrayList<Unit>();
        if (needQX == 1) {//考虑权限范围
            if (user.getUserRole().contains("所")) {
                unitList.add(selectUnitByID(user.getUserDW3()    ));
            } else if (user.getUserRole().contains("分")) {
                unitList.add(selectUnitByID(user.getUserDW2()));
                unitList.add(selectUnitByID(user.getUserDW3()));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW2()), 3, needBA));
            } else if (user.getUserRole().contains("市")) {
                unitList.add(selectUnitByID(user.getUserDW1()));
                unitList.add(selectUnitByID(user.getUserDW2()));
                unitList.add(selectUnitByID(user.getUserDW3()));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 2, needBA));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 3, needBA));
            }
        } else {
            if (needLevel == 2) {
                unitList.add(selectUnitByID(user.getUserDW1()));
                unitList.add(selectUnitByID(user.getUserDW2()));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 2, needBA));

            } else if (needLevel == 3) {
                unitList.add(selectUnitByID(user.getUserDW1()));
                unitList.add(selectUnitByID(user.getUserDW2()));
                unitList.add(selectUnitByID(user.getUserDW3()));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 2, needBA));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 3, needBA));
            } else {
                unitList.add(selectUnitByID(user.getUserDW1()));
                unitList.add(selectUnitByID(user.getUserDW2()));
                unitList.add(selectUnitByID(user.getUserDW3()));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 2, needBA));
                unitList.addAll(GetUnitDown(selectUnitByID(user.getUserDW1()), 3, needBA));
            }


        }

        return unitList;
    }


    public List<Unit> GetUnitDown(Unit unit, Integer level, Integer needBA)//取单位下级单位
    {
        List<Unit> unitList;

        String sql;

        sql = "SELECT DW_DM AS unitID,DW_WB AS unitName,DW_BA AS unitBA,DW_DJ AS unitLevel,DW_SJ AS unitSJ,DW_PATH AS unitPath from sys_dw where DW_PATH LIKE '%" + unit.getUnitId() + "%' AND (DW_SJ = '" + unit.getUnitId() + "' OR DW_DM = '" + unit.getUnitId() + "')";
        if (needBA == 0 || needBA == 1) {
            sql = sql + " AND DW_BA = '" + String.valueOf(needBA) + "'";
        }

        if (level >= 0) {
            sql = sql + " AND DW_DJ = '" + String.valueOf(level) + "'";
        }
        List<Unit> unitListZhiJie = unitMapper.SelectUnitBySQL(sql);

        if (!unitListZhiJie.isEmpty()) {
            unitList = unitListZhiJie;
        } else {
            sql = "SELECT DW_DM AS unitID,DW_WB AS unitName,DW_BA AS unitBA,DW_DJ AS unitLevel,DW_SJ AS unitSJ,DW_PATH AS unitPath from sys_dw where DW_PATH LIKE '%" + unit.getUnitId() + "%'";
            if (needBA == 0 || needBA == 1) {
                sql = sql + " AND DW_BA = '" + String.valueOf(needBA) + "'";
            }

            if (level >= 0) {
                sql = sql + " AND DW_DJ = '" + String.valueOf(level) + "'";
            }
            unitListZhiJie = unitMapper.SelectUnitBySQL(sql);
            unitList = unitListZhiJie;
        }


        return unitList;
    }

    public List<User> GetUnitUser(Unit unit, Integer needBA)//取单位下级单位
    {
        List<User> userList;

        String sql;

        sql = "SELECT ZH_SF AS userSF FROM sys_zh WHERE ZH_DW_3 IN" + UnitListIDToSQLIn(GetUnitDown(unit, 3, 1));
        if (needBA == 1) {
            sql = sql + " AND ZH_QX LIKE '%办%'";
        }

        userList = userMapper.SelectUserBySQL(sql);


        return userList;
    }

    public List<User> GetUnitFZY(Unit unit)//取单位下级单位
    {
        List<User> userList;

        String sql;

        sql = "SELECT ZH_SF AS userSF FROM sys_zh WHERE ZH_DW_3 IN" + UnitListIDToSQLIn(GetUnitDown(unit, 3, 1));

            sql = sql + " AND ZH_QX LIKE '%修%'";


        userList = userMapper.SelectUserBySQL(sql);


        return userList;
    }

}
