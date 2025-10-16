<template>
  <div>

    <div class="card" style="margin-bottom: 5px;">
      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件类别</span>
      <el-select v-model="data.form.ajZL" style="width: 100px; margin-right: 10px" placeholder="案件类别">
        <el-option label="刑事案件" value="0"></el-option>
        <el-option label="行政案件" value="1"></el-option>
      </el-select>

      <span style="font-weight: bold;font-size: 12px;margin: 5px">案件编号</span>
      <el-input v-model="data.form.ajBH" style="width: 250px; margin-right: 10px" placeholder="案件编号"></el-input>


      <el-button type="primary" @click="load">查询</el-button>
        </div>
    <div class="card" style="margin-bottom: 5px">
      <div style="margin:20px">
        <el-text :textContent="data.xqData" style="white-space: pre-line"></el-text>
      </div>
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
  pageSize: 20,
  total: 0,
  formVisible: false,
  form: {},
  xqData: "",
  name: null,
  unitCanSeeData: []
})

// 查询
const load = () => {
  if (data.form.ajBH == null) {
    ElMessage.error("案件编号不能为空")
  } else {
    request.get('/ajlb/selectAJXQ', {
      params: {
        userSF: encode(data.user.userSF),
        ajZL: encode(data.form.ajZL),
        ajBH: encode(data.form.ajBH)
      }

    }).then(res => {
      data.xqData = res.data
      if (res.data == null) {
        ElMessage.info("未查询到相关数据")
      }

    })

  }

}

const Initialize = () => {//初始化
  data.form.ajZL = "刑事案件";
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

</script>