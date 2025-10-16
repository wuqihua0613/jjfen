<template>
  <div>

    <div class="card" style="margin-bottom: 5px;">
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件类别</span>
      <el-select v-model="data.form.ajZL" style="width: 100px; margin-right: 10px" placeholder="案件类别">
        <el-option label="刑事案件" value="0"></el-option>
        <el-option label="行政案件" value="1"></el-option>
      </el-select>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">案件名称</span>
      <el-input v-model="data.form.ajMC" style="width: 250px; margin-right: 10px" placeholder="案件名称"></el-input>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件编号</span>
      <el-input v-model="data.form.ajBH" style="width: 250px; margin-right: 10px" placeholder="案件编号"></el-input>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">办案单位</span>
      <el-select v-model="data.form.ajBADW" filter-method style="width: 300px; margin-right: 10px"
                 placeholder="办案单位">
        <el-option
            v-for="item in data.unitCanSeeData"
            :key="item.unitId"
            :label="item.unitName"
            :value="item.unitId"
            @change="relatedMainequ"
        >
        </el-option>
      </el-select>
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件状态</span>
      <el-select v-model="data.form.ajZT" style="width: 250px; margin-right: 10px" placeholder="案件状态">
        <el-option label="全部" value=""></el-option>
        <el-option label="未办结（行政案件）" value="xzwbj"></el-option>
        <el-option label="已办结（行政案件）" value="xzybj"></el-option>
        <el-option label="未立案（刑事案件）" value="xswla"></el-option>
        <el-option label="已立案（刑事案件）" value="xsyla"></el-option>
      </el-select>
      <br/>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">办案人员</span>
      <el-input v-model="data.form.ajBAR" style="width: 100px; margin-block: 5px;margin-right: 10px"
                placeholder="办案人姓名"></el-input>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">主办人员</span>
      <el-input v-model="data.form.ajZB" style="width: 91px; margin-right: 10px" placeholder="主办人姓名"></el-input>
      <span style="font-weight: bold;font-size: 12px; margin: 5px">协办人员</span>
      <el-input v-model="data.form.ajXB" style="width: 91px; margin-right: 10px" placeholder="协办人姓名"></el-input>


      <span style="font-weight: bold;font-size: 12px; margin: 5px">受理日期</span>
      <el-date-picker v-model="data.form.ajSLRQ" style="width: 250px; margin-right: 10px " type="daterange"
                      unlink-panels="true" start-placeholder="开始日期" end-placeholder="结束日期"
                      range-separator="至" value-format="YYYY-MM-DD"></el-date-picker>

      <el-button type="primary" @click="load">查询</el-button>
      <!--<el-button type="info" style="margin: 5px" @click="reset">重置</el-button>-->
    </div>

    <div class="card" style="margin-bottom: 5px">
      <!--  <div style="margin-bottom: 10px" v-if="data.user.userRole.includes('管')">
          <el-button type="primary" @click="handleAdd">新增</el-button>
        </div> -->
      <el-table :data="data.tableData" stripe border="true">

        <el-table-column label="案件编号" width="220" prop="ajbh"></el-table-column>
        <el-table-column label="案件名称" width="220" prop="ajmc"></el-table-column>
        <el-table-column label="案件积分" width="90" prop="ajjf"></el-table-column>
        <el-table-column label="数量分数" width="90" prop="ajjfsl"></el-table-column>
        <el-table-column label="效率分数" width="90" prop="ajjfxl"></el-table-column>
        <!-- <el-table-column label="质量分数" width="90" prop="ajjfzl"></el-table-column>-->
        <el-table-column label="质量评分" width="90" prop="ajzlpf"></el-table-column>
        <el-table-column label="办案单位" width="330" prop="ajbadw"></el-table-column>
        <el-table-column label="主办人员" width="90" prop="ajzbxm"></el-table-column>
        <el-table-column label="协办人员" width="90" prop="ajxbxm"></el-table-column>
        <el-table-column label="受理日期" width="120" prop="ajslsj"></el-table-column>
        <el-table-column label="立案日期" width="120" prop="ajlasj"></el-table-column>
        <!-- <el-table-column label="结案/移送起诉日期" width="120" prop="ajjasj"></el-table-column>-->
        <el-table-column label="操作" align="center" width="180" fixed="right">

          <template #default="scope">
            <el-button type="primary" @click="loadAJXQ(scope.row.ajbh)"
            >详情
            </el-button>
            <el-button type="scuess" @click="handleDelete(scope.row.id)" v-if="data.user.userRole.includes('修')">标注
            </el-button>
          </template>
        </el-table-column>

      </el-table>
    </div>

    <div class="card"><!-- 翻页 -->
      <el-pagination background layout="prev, pager, next, jumper, total" v-model:page-size="data.pageSize"
                     v-model:current-page="data.pageNum" @update:current-page="handlePageChange" :total="data.total"/>
    </div>

    <el-dialog title="案件分数详情" width="50%" v-model="data.xqShow" :close-on-click-modal="false" destroy-on-close>
      <div style="margin:20px">
        <el-text :textContent="data.xqData" style="white-space: pre-line"></el-text>
      </div>
      <template #footer>
      <span class="dialog-footer">
      <!--  <el-button @click="data.formVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">保 存</el-button>-->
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
  pageSize: 20,
  total: 0,
  formVisible: false,
  form: {},
  tableData: [],
  name: null,
  unitCanSeeData: [],
  xqShow: false,
  xqData: null
})

// 分页查询
const load = () => {
  if (data.form.ajBADW == null) {
    ElMessage.error("请选择办案单位")
  } else if (data.form.ajSLRQ == null) {
    ElMessage.error("请选择时间范围")
  } else {
    request.get('/ajlb/selectPage', {
      params: {
        pageNum: data.pageNum,
        pageSize: data.pageSize,
        userSF: encode(data.user.userSF),
        ajZL: encode(data.form.ajZL),
        scoreMethod: encode(0),
        ajBADW: encode(data.form.ajBADW),
        ajMC: encode(data.form.ajMC),
        ajBH: encode(data.form.ajBH),
        ajZT: encode(data.form.ajZT),
        ajBAR: encode(data.form.ajBAR),
        ajZB: encode(data.form.ajZB),
        ajXB: encode(data.form.ajXB),
        ajSLRQKS: data.form.ajSLRQ[0],
        ajSLRQJS: data.form.ajSLRQ[1]
      }

    }).then(res => {
      data.tableData = res.data?.list
      data.total = res.data?.total
      if (res.data?.list == null) {
        ElMessage.info("未查询到相关数据")
      }
    })

  }
  // ElMessage.info("加载数据，请稍候")

}

const loadAJXQ = (bh) => {
  data.xqData ="加载中...."
  if (data.form.ajBADW == null) {
    ElMessage.error("请选择办案单位")
  } else if (data.form.ajSLRQ == null) {
    ElMessage.error("请选择时间范围")
  } else {
        request.get('/ajlb/selectAJXQ', {
      params: {
        userSF: encode(data.user.userSF),
        ajZL: encode(data.form.ajZL),
        ajBH: encode(bh)
      }

    }).then(res => {
      data.xqData = res.data
      if (res.data == null) {
        ElMessage.info("未查询到相关数据")
      }
    })
  }
  data.xqShow = true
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
      needQX: 1,
      needLevel: 0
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