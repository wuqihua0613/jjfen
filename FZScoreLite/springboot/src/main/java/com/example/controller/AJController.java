package com.example.controller;

import com.example.common.Result;
import com.example.entity.AJ;
import com.example.service.AJService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("/selectPage/ajZL/{ajZL}/scoreMethod/{scoreMethod}/ajDWDM/{ajDWDM}")
    public Result selectPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "30") Integer pageSize, @PathVariable String ajZL,@PathVariable  String scoreMethod,@PathVariable String ajDWDM) {


        PageInfo<AJ> pageInfo = ajService.selectPage( pageNum, pageSize, ajZL,scoreMethod, ajDWDM);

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
}
