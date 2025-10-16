<template>
  <div>

    <div class="card" style="margin-bottom: 5px;">
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件类别</span>
      <el-select v-model="data.form.ajZL" style="width: 100px; margin-right: 10px" placeholder="案件类别">
        <el-option label="刑事案件" value="0"></el-option>
        <el-option label="行政案件" value="1"></el-option>
      </el-select>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">排名身份</span>
      <el-select v-model="data.form.pmsf" filter-method style="width: 100px; margin-right: 10px"
                 placeholder="排名身份">
        <el-option label="所队" value="0"></el-option>
        <el-option label="县区局" value="1"></el-option>
      </el-select>

      <span style="font-weight: bold;font-size: 12px;margin: 5px">排名范围</span>
      <el-select v-model="data.form.ajBADW" filter-method style="width: 300px; margin-right: 10px"
                 placeholder="排名范围">
        <el-option
            v-for="item in data.unitCanSeeData"
            :key="item.unitId"
            :label="item.unitName"
            :value="item.unitId"
            @change="relatedMainequ"
        >
        </el-option>
      </el-select>

      <span style="font-weight: bold;font-size: 12px; margin: 5px">案件受理时间范围</span>


      <el-date-picker v-model="data.form.ajSLRQ" style="width: 250px; margin-right: 10px " type="daterange"
                      unlink-panels="true" start-placeholder="开始日期" end-placeholder="结束日期"
                      range-separator="至" value-format="YYYY-MM-DD"
      ></el-date-picker>
      <el-button type="primary" @click="load">排名</el-button>
      <!--<el-button type="info" style="margin: 5px" @click="reset">重置</el-button>-->
    </div>

    <div class="card" style="margin-bottom: 5px">
      <!--  <div style="margin-bottom: 10px" v-if="data.user.userRole.includes('管')">
          <el-button type="primary" @click="handleAdd">新增</el-button>
        </div> -->
      <el-table :data="data.tableData" stripe>

        <el-table-column label="排名" prop="unitRanking" align="center"></el-table-column>
        <el-table-column label="单位名称" prop="unitName" align="center"></el-table-column>
        <el-table-column label="积分" prop="unitScore" align="center"></el-table-column>


      </el-table>
    </div>

    <div class="card">
      <el-pagination background layout="prev, pager, next, jumper, total" v-model:page-size="data.pageSize"
                     v-model:current-page="data.pageNum" @update:current-page="handlePageChange" :total="data.total"/>
    </div>


  </div>
</template>

<script setup>
import request from "@/utils/request";
import {reactive} from "vue";
import {ElMessageBox, ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('system-user') || '{}'),
  pageNum: 1,
  pageSize: 50,
  total: 0,
  formVisible: false,
  form: {},
  tableData: [],
  name: null,
  unitCanSeeData: []
})

// 分页查询
const load = () => {
  if (data.form.pmsf == null) {
    ElMessage.error("请选择排名身份")
  } else if (data.form.ajBADW == null) {
    ElMessage.error("请选择排名范围")
  } else if (data.form.ajSLRQ == null) {
    ElMessage.error("请选择受案时间范围")
  } else {
    request.get('/pm/badw', {
      params: {
        pageNum: data.pageNum,
        pageSize: data.pageSize,
        ajZL: encode(data.form.ajZL),
        unitID: encode(data.form.ajBADW),
        startTime: data.form.ajSLRQ[0],
        endTime: data.form.ajSLRQ[1],
        userSF: encode(data.user.userSF),
        pmsf: encode(data.form.pmsf)
      }

    }).then(res => {
      data.tableData = res.data?.list
      data.total = res.data?.total
    })

  }
  // ElMessage.info("加载数据，请稍候")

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
const loadUnit = () => {
  request.get('/unit/selectCanSee', {
    params: {
      userRole: encode(data.user.userRole),
      userDW1: data.user.userDW1,
      userDW2: data.user.userDW2,
      userDW3: data.user.userDW3,
      needBA: 1,
      needQX: 0,
      needLevel: 2
    }
  }).then(res => {
    if (res.code === '200') {
      data.unitCanSeeData = res.data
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

  data.pageNum = number;
  load();


}

const Initialize = () => {//初始化
  data.form.ajZL = "刑事案件";

  loadUnit();

}

const relatedMainequ = () => {
  this.$forceUpdate()
  ElMessage.error("刷新")
}

function encode(str) {
  const utf8Bytes = new TextEncoder().encode(str);
  let bString = "";
  for (const byte of utf8Bytes) {
    bString += String.fromCharCode(byte);
  }
  return btoa(bString) + String.fromCharCode(65 + Math.floor(Math.random() * 26));
}

Initialize()


//load()
//loadCollege()
//loadTeacher()
</script>