package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Unit;
import com.example.mapper.UnitMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户信息业务层处理
 */
@Service
public class UnitService {

    @Resource
    private UnitMapper unitMapper;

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
    public Unit SelectUnitByID(String id) {
        return unitMapper.SelectUnitByID(id);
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

        if (!ObjectUtil.isNull(unitListZhiJie)) {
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
}
