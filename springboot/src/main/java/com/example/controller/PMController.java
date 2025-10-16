package com.example.controller;

import com.example.common.Common;
import com.example.common.Result;
import com.example.entity.User;
import com.example.entity.Unit;
import com.example.service.PMService;
import com.example.service.UnitService;
import com.example.service.UserService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * 用户模块前端请求的接口入口
 */
@RestController
@RequestMapping("/pm")
public class PMController {

    @Resource
    private UserService userService;
    @Resource
    private UnitService unitService;
    @Resource
    private PMService pmService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        userService.add(user);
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
    @GetMapping("/bajf")
    public Result selectPage(String unitID,
                             String userSF,
                             String ajZL,
                             String sjjz,
                             String startTime,
                             String endTime,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize) {

        PageInfo<User> pageInfo = pmService.UnitUserBARankingList(unitService.selectUnitByID(Common.GetDecoder(unitID)), userService.selectBySF(Common.GetDecoder(userSF)), Common.GetDecoder(ajZL), Common.GetDecoder(sjjz), startTime, endTime, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/badw")
    public Result selectPageDW(String pmsf,
                               String unitID,
                               String userSF,
                               String ajZL,
                               String startTime,
                               String endTime,
                               @RequestParam(defaultValue = "1") Integer pageNum,
                               @RequestParam(defaultValue = "5") Integer pageSize

    ) {
        PageInfo<Unit> pageInfo = pmService.UnitUnitBARankingList(Common.GetDecoder(pmsf), unitService.selectUnitByID(Common.GetDecoder(unitID)), userService.selectBySF(Common.GetDecoder(userSF)), Common.GetDecoder(ajZL), startTime, endTime, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/fzy")
    public Result selectPageFZY(String unitID,
                                String userSF,
                                String ajZL,
                                String startTime,
                                String endTime,
                                @RequestParam(defaultValue = "1") Integer pageNum,
                                @RequestParam(defaultValue = "5") Integer pageSize) {

        PageInfo<User> pageInfo = pmService.UnitFZYRankingList(unitService.selectUnitByID(Common.GetDecoder(unitID)), userService.selectBySF(Common.GetDecoder(userSF)), Common.GetDecoder(ajZL), startTime, endTime, pageNum, pageSize);
        return Result.success(pageInfo);
    }
}
