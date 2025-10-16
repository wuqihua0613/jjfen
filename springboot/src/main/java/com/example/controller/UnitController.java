package com.example.controller;

import com.example.common.Common;
import com.example.common.Result;
import com.example.entity.Unit;
import com.example.entity.User;
import com.example.service.UnitService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户模块前端请求的接口入口
 */
@RestController
@RequestMapping("/unit")
public class UnitController {

    @Resource
    private UnitService unitService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
       // unitService.add(user);
        return Result.success();
    }

    /**
     * 更新
     */
    @PutMapping("/update")
    public Result update(@RequestBody User user) {
       // userService.updateById(user);
        return Result.success();
    }

    /**
     * 根据id删除
     */
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
       // userService.deleteById(id);
        return Result.success();
    }

    /**
     * 根据id查询
     */
  /*  @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
       // User user = userService.selectById(id);
        return Result.success(user);
    }*/


    /**
     * 分页查询
     *//*
    @GetMapping("/selectPage")
    public Result selectPage(User user,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize) {
        PageInfo<User> pageInfo = userService.selectPage(user, pageNum, pageSize);
        return Result.success(pageInfo);
    }*/

    @GetMapping("/selectCanSee")
        public Result selectCanSee( String userRole,
                                   String userDW1,
                                   String userDW2,
                                  String userDW3,
                                  Integer needBA,
                                    Integer needQX,
                                    Integer needLevel) {
        List<Unit> list = unitService.GetUnitCanSee(Common.GetDecoder( userRole), userDW1, userDW2, userDW3, needBA,needQX,needLevel);
        return Result.success(list);
    }
}
