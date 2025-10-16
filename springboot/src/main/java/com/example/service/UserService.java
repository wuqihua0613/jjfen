package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Account;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * 用户信息业务层处理
 */
@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    public void add(User user) {
      /*  // 做一些逻辑处理
        User dbStudent = userMapper.selectByUsername(user.getUsername());
        if (ObjectUtil.isNotEmpty(dbStudent)) {
            throw new CustomException("用户名已存在");
        }
        if (ObjectUtil.isEmpty(user.getPassword())) {
            user.setPassword("111111");
        }
        if (ObjectUtil.isEmpty(user.getName())) {
            user.setName(user.getUsername());
        }*/
       // user.setRole("User");
        //user.setScore(0);

        userMapper.insert(user);
    }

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
        public User login(Account account) {
        User dbUser = userMapper.selectByUserSF(account.getUserSF());
      if (ObjectUtil.isNull(dbUser)) {
          throw new CustomException("用户不存在");
        }

       if (!(account.getUserMM().equals(dbUser.getUserPassword()))) {
            throw new CustomException("密码错误");
        }
       try{
       InetAddress localHost=InetAddress.getLocalHost();
            userMapper.loginWriteIn(account.getUserSF(),localHost.getHostAddress());}
       catch (UnknownHostException e)
       {
           e.printStackTrace();
       }
        return dbUser;
    }

    /**
     * 注册
     */
    public void register(Account account) {
        User user = new User();
      //  user.setUsername(account.getUsername());
        user.setPassword(account.getUserMM());
        add(user);
    }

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
    public User selectBySF(String sf) {
        return userMapper.selectByUserSF(sf);
    }
}
