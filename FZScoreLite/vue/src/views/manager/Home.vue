<template>
  <div>
    <div class="card" style="line-height: 30px; margin-bottom: 5px">
      <div>欢迎 {{ data.user.userName }} 同志使用执法办案积分系统,祝您工作顺利！</div>
    </div>
    <div style="display: flex">
      <div class="card" style="flex: 50%">
        <div style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">消息通知</div>
        <el-timeline>
          <el-timeline-item
              v-for="(item, index) in data.noticeData"
              :key="index"
              :timestamp="item.time"

          >
            <div style="font-size: 12px; font-weight: bold; padding: 00px 00px 5px 00px"> {{ item.sender }}：</div>{{ item.content }}
          </el-timeline-item>
        </el-timeline>
      </div>
      <div style="flex: 50%; margin-left: 5px" class="card">

        <div style="margin-top: 10px">
          <span style="font-weight: bold">项目标题：</span>
          <span>执法办案积分系统Lite</span>
        </div>
        <div style="margin-top: 10px">
          <span style="font-weight: bold">项目技术栈：</span>
          <span>Springboot3、MyBatis、Vue3、Element-Plus、MySQL</span>
        </div>
        <div style="margin-top: 10px">
          <span style="font-weight: bold">项目功能描述：</span>
          <span>xxxx</span>
        </div>
        <div style="margin-top: 10px">项目功能描述：</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import request from "@/utils/request";
import {ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('system-user') || '{}'),
  noticeData: []
})

const loadNotice = () => {
  let user = JSON.parse(localStorage.getItem('system-user') || '{}')
  request.get('/notice/selectAll/userSF/'+user.userSF+'/userDW1/'+user.userDW1+'/userDW2/'+user.userDW2+'/userDW3/'+user.userDW3).then(res => {
        if (res.code === '200') {
      data.noticeData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}

loadNotice()
</script>