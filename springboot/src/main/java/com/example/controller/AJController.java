package com.example.controller;

import com.example.common.Common;
import com.example.common.Result;
import com.example.entity.AJ;
import com.example.service.AJService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 课程信息前端请求的接口入口
 */
@RestController
@RequestMapping("/ajlb")
public class AJController {

    @Resource
    private AJService ajService;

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
            @RequestParam(defaultValue = "") String userSF,
            @RequestParam(defaultValue = "0") String ajZL,
            @RequestParam(defaultValue = "") String ajBADW,
            @RequestParam(defaultValue = "") String ajMC,
            @RequestParam(defaultValue = "") String ajBH,
            @RequestParam(defaultValue = "") String ajZT,
            @RequestParam(defaultValue = "") String ajBAR,
            @RequestParam(defaultValue = "") String ajZB,
            @RequestParam(defaultValue = "") String ajXB,
            @RequestParam(defaultValue = "") String ajSLRQKS,
            @RequestParam(defaultValue = "") String ajSLRQJS
    ) {

        PageInfo<AJ> pageInfo = ajService.selectPage(pageNum, pageSize,Common.GetDecoder(userSF), Common.GetDecoder(ajZL), Common.GetDecoder(ajBADW), Common.GetDecoder(ajMC), Common.GetDecoder(ajBH), Common.GetDecoder(ajZT), Common.GetDecoder(ajBAR), Common.GetDecoder(ajZB), Common.GetDecoder(ajXB), ajSLRQKS, ajSLRQJS);
        return Result.success(pageInfo);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll() {
        List<AJ> list = ajService.selectAll();
        return Result.success(list);
    }

    @GetMapping("/selectAJXQ")
    public Result selectAJXQ(@RequestParam(defaultValue = "") String userSF,
            @RequestParam(defaultValue = "0") String ajZL,
                             @RequestParam(defaultValue = "") String ajBH) {
        String str = ajService.ajxq( Common.GetDecoder(userSF), Common.GetDecoder(ajZL),  Common.GetDecoder(ajBH));
        return Result.success(str);

    }
}
