<template>
  <div>

    <div class="card" style="margin-bottom: 5px;">
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件类别</span>
      <el-select v-model="data.form.ajZL" style="width: 100px; margin-right: 10px" placeholder="刑事案件">
        <el-option label="刑事案件" value=0></el-option>
        <el-option label="行政案件" value=1></el-option>
      </el-select>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">案件名称</span>
      <el-input v-model="data.form.ajMC" style="width: 250px; margin-right: 10px" placeholder="案件名称"></el-input>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件编号</span>
      <el-input v-model="data.form.ajBH" style="width: 250px; margin-right: 10px" placeholder="案件编号"></el-input>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">办案单位</span>
      <el-select v-model="data.form.ajBADW" filterable style="width: 300px; margin-right: 10px" placeholder="办案单位">
        <el-option
            v-for="item in data.collegeData"
            :key="item.id"
            :label="item.name"
            :value="item.id">
        </el-option>
      </el-select>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件状态</span>
      <el-select v-model="data.ajzt" style="width: 250px; margin-right: 10px" placeholder="案件状态">
        <el-option label="全部" value="all"></el-option>
        <el-option label="未办结（行政案件）" value="xzwbj"></el-option>
        <el-option label="已办结（行政案件）" value="xzybj"></el-option>
        <el-option label="未立案（刑事案件）" value="xswla"></el-option>
        <el-option label="已立案（刑事案件）" value="xsyla"></el-option>
      </el-select>
      <br/>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">办案人员</span>
      <el-input v-model="data.ajbar" style="width: 100px; margin-right: 10px" placeholder="办案人姓名"></el-input>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">主办人员</span>
      <el-input v-model="data.ajzb" style="width: 91px; margin-right: 10px" placeholder="主办人姓名"></el-input>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">协办人员</span>
      <el-input v-model="data.ajxb" style="width: 91px; margin-right: 10px" placeholder="协办人姓名"></el-input>


      <span style="font-weight: bold;font-size: 12px; margin: 5px">受理日期</span>
      <el-date-picker v-model="data.ajsarq" style="width: 250px; margin-right: 10px " type="daterange"
                      unlink-panels="true" start-placeholder="开始日期" end-placeholder="结束日期"
                      range-separator="至"></el-date-picker>

      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="info" style="margin: 5px" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <!--  <div style="margin-bottom: 10px" v-if="data.user.userRole.includes('管')">
          <el-button type="primary" @click="handleAdd">新增</el-button>
        </div> -->
      <el-table :data="data.tableData" stripe border="true">
        <!--   <el-table-column label="案件编号" prop="name"></el-table-column>
           <el-table-column label="课程介绍" prop="content" show-overflow-tooltip></el-table-column>
           <el-table-column label="课程学分" prop="score"></el-table-column>
           <el-table-column label="授课教师" prop="teacherName"></el-table-column>
           <el-table-column label="开班人数" prop="num"></el-table-column>
           <el-table-column label="上课时间" prop="time"></el-table-column>
           <el-table-column label="上课地点" prop="location"></el-table-column>
           <el-table-column label="所属学院" prop="collegeName"></el-table-column>
           <el-table-column label="已选人数" prop="alreadyNum"></el-table-column>
           <el-table-column label="操作" align="center" width="160" v-if="data.user.userRole.includes('管')">
             <template #default="scope" v-if="data.user.role === 'ADMIN'">
               <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>
               <el-button type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
             </template>
             <template #default="scope" v-else>
               <el-button type="primary" @click="choiceCourse(scope.row)" :disabled="scope.row.num === scope.row.alreadyNum">选课</el-button>
             </template>
           </el-table-column>-->
        <el-table-column label="案件编号" width="220" prop="ajbh"></el-table-column>
        <el-table-column label="案件名称" width="220" prop="ajmc"></el-table-column>
        <el-table-column label="案件积分" width="90" prop="ajJF"></el-table-column>
        <el-table-column label="数量分数" width="90" prop="ajJFSL"></el-table-column>
        <el-table-column label="效率分数" width="90" prop="ajJFXL"></el-table-column>
        <el-table-column label="质量分数" width="90" prop="ajJFZL"></el-table-column>
        <el-table-column label="质量评分" width="90" prop="ajZLPF"></el-table-column>
        <el-table-column label="办案单位" width="300" prop="ajBADW"></el-table-column>
        <el-table-column label="主办人员" width="90" prop="ajZBXM"></el-table-column>
        <el-table-column label="协办人员" width="90" prop="ajXBXM"></el-table-column>
        <el-table-column label="受理时间" width="120" prop="ajSLSJ"></el-table-column>
        <el-table-column label="立案时间" width="120" prop="ajLASJ"></el-table-column>
        <el-table-column label="结案/移送起诉时间" width="120" prop="ajJASL"></el-table-column>
        <el-table-column label="操作" align="center" width="120" fixed="right">
          <template #default="scope" v-if="data.user.role === 'ADMIN'">
            <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
            <el-button type="danger" @click="handleDelete(scope.row.id)" v-if="data.user.userRole.includes('管')">删除
            </el-button>
          </template>
          <template #default="scope" v-else>
            <el-button type="primary" @click="choiceCourse(scope.row)"
                       :disabled="scope.row.num === scope.row.alreadyNum">选课
            </el-button>
          </template>
        </el-table-column>

      </el-table>
    </div>

    <div class="card">
      <el-pagination background layout="prev, pager, next" v-model:page-size="data.pageSize"
                     v-model:current-page="data.pageNum"  :total="data.total"/>
    </div>

    <el-dialog title="课程信息" width="40%" v-model="data.formVisible" :close-on-click-modal="false" destroy-on-close>
      <el-form :model="data.form" label-width="100px" style="padding-right: 50px">
        <el-form-item label="课程名称" prop="name">
          <el-input v-model="data.form.name" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="课程介绍" prop="content">
          <el-input type="textarea" :rows="4" v-model="data.form.content" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="课程学分" prop="score">
          <el-input v-model="data.form.score" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="授课教师" prop="teacherId">
          <el-select v-model="data.form.teacherId" placeholder="请选择教师">
            <el-option
                v-for="item in data.teacherData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="开班人数" prop="num">
          <el-input v-model="data.form.num" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="上课时间" prop="time">
          <el-input v-model="data.form.time" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="上课地点" prop="location">
          <el-input v-model="data.form.location" autocomplete="off"/>
        </el-form-item>
        <el-form-item label="所属学院" prop="content">
          <el-select v-model="data.form.collegeId" placeholder="请选择学院">
            <el-option
                v-for="item in data.collegeData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
      <span class="dialog-footer">
        <el-button @click="data.formVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">保 存</el-button>
      </span>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import request from "@/utils/request";
import {reactive} from "vue";
import {ElMessageBox, ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('system-user') || '{}'),
  pageNum: 1,
  pageSize: 30,
  total: 0,
  formVisible: false,
  form: {},
  tableData: [],
  name: null,

})

// 分页查询
const load = () => {
  ElMessage.info("开始加载数据，请稍候")
  ElMessage.info(data.pageNum)
  request.get('/ajlb/selectPage/ajZL/' + data.form.ajZL + '/scoreMethod/' + '0' + '/ajDWDM/210304420000'  /*+data.form.ajBADW*/, {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,

    }
  }).then(res => {

    data.tableData = res.data?.list
    data.total = res.data?.total
  })

}

// 新增
const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}

// 编辑
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}

// 新增保存
const add = () => {
  request.post('/course/add', data.form).then(res => {
    if (res.code === '200') {
      load()
      ElMessage.success('操作成功')
      data.formVisible = false
    } else {
      ElMessage.error(res.msg)
    }
  })
}

// 编辑保存
const update = () => {
  request.put('/course/update', data.form).then(res => {
    if (res.code === '200') {
      load()
      ElMessage.success('操作成功')
      data.formVisible = false
    } else {
      ElMessage.error(res.msg)
    }
  })
}

// 弹窗保存
const save = () => {
  // data.form有id就是更新，没有就是新增
  data.form.id ? update() : add()
}

// 删除
const handleDelete = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗?', '删除确认', {type: 'warning'}).then(res => {
    request.delete('/course/deleteById/' + id).then(res => {
      if (res.code === '200') {
        load()
        ElMessage.success('操作成功')
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
  })
}

// 重置
const reset = () => {
  data.name = null
  load()
}

const loadCollege = () => {
  request.get('/college/selectAll').then(res => {
    if (res.code === '200') {
      data.collegeData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const loadTeacher = () => {
  request.get('/teacher/selectAll').then(res => {
    if (res.code === '200') {
      data.teacherData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const choiceCourse = (row) => {
  let courseData = JSON.parse(JSON.stringify(row))
  courseData.studentId = data.user.id
  request.post('/choice/add', courseData).then(res => {
    if (res.code === '200') {
      ElMessage.success('恭喜你选课成功！')
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const handlePageChange = (number) => {

  //ElMessage.info(number)
  ElMessage.info(data.pageNum)
  //load();
  data.pageNum = number;


}
//load()
//loadCollege()
//loadTeacher()
</script>