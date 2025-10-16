package com.example.controller;

import com.example.common.Common;
import com.example.common.Result;
import com.example.entity.Risk;
import com.example.service.RiskService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 前端请求的接口入口
 */
@RestController
@RequestMapping("/risk")
public class RiskController {

    @Resource
    private RiskService riskService;

    /**
     * 新增
     */
    /*@PostMapping("/add")
    public Result add(@RequestBody Course course) {
        courseService.add(course);
        return Result.success();
    }*/

    /**
     * 更新
     */
    /*@PutMapping("/update")
    public Result update(@RequestBody Course course) {
        courseService.updateById(course);
        return Result.success();
    }*/

    /**
     * 根据id删除
     */
    /*@DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        courseService.deleteById(id);
        return Result.success();
    }*/


    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize,
            @RequestParam(defaultValue = "0") String ajZL,
            @RequestParam(defaultValue = "") String ajBADW,
            @RequestParam(defaultValue = "") String ajMC,
            @RequestParam(defaultValue = "") String ajBH,
           @RequestParam(defaultValue = "") String ajBAR,
            @RequestParam(defaultValue = "") String ajZB,
            @RequestParam(defaultValue = "") String ajXB
             ) {

        PageInfo<Risk> pageInfo = riskService.selectPage( pageNum, pageSize, Common.GetDecoder(ajZL), Common.GetDecoder(ajBADW),Common.GetDecoder( ajMC),Common.GetDecoder(ajBH),Common.GetDecoder(ajBAR),Common.GetDecoder(ajZB),Common.GetDecoder(ajXB));
        return Result.success(pageInfo);
    }


}
