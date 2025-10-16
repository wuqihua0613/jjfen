<template>
  <div>
    <div class="card" style="line-height: 30px; margin-bottom: 5px">
      <div>欢迎 {{ data.user.userName }} 同志使用执法办案积分系统,祝您工作顺利！</div>
    </div>

    <div style="display: flex">
      <!--消息-->
      <div class="card" style="flex: 50%">
        <div style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">消息通知</div>
        <el-timeline>
          <el-timeline-item
              v-for="(item, index) in data.noticeData"
              :key="index"
              :timestamp="item.time"

          >
            <div style="font-size: 12px; font-weight: bold; padding: 00px 00px 5px 00px"> {{ item.sender }}：</div>
            {{ item.content }}
          </el-timeline-item>
        </el-timeline>
      </div>
      <!--风险-->
      <div style="flex: 50%; margin-left: 5px" class="card">
        <div style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">风险预警<a
            style="font-size: 14px; font-weight:lighter" href="ajfx"> [查看更多风险情况] </a></div>
        <el-timeline>
          <el-timeline-item
              v-for="(item, index) in data.noticeData"
              :key="index"
              :timestamp="item.time"

          >
            <div style="font-size: 12px; font-weight: bold; padding: 00px 00px 5px 00px"> {{ item.sender }}：</div>
            {{ item.content }}
          </el-timeline-item>
        </el-timeline>
        <!--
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
        <div style="margin-top: 10px">项目功能描述：</div>-->
      </div>

    </div>

    <div class="card" style="line-height: 30px; margin-top: 5px"><!-- 数据中心 -->
      <div> <!-- 标题 选项 -->
        <span style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">数据中心</span>
        <el-select filter-method style="width: 100px; margin-right: 10px"
                   placeholder="个人">
          <el-option label="个人" value="a"></el-option>
          <el-option label="所队" value="3"></el-option>
          <el-option label="县区局" value="2"></el-option>
          <el-option label="市局" value="1"></el-option>
        </el-select>
        <el-button type="primary" @click="load">加载</el-button>
      </div>


      <div class="card" style="line-height: 30px; margin-top: 20px"><!-- 案件办理情况 -->
        <div style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">案件办理情况</div><!-- 标题 -->
        <div style="display: flex "><!-- 标题外内容 -->
          <div style="width: 18%;padding: 10px;"><!-- 左侧 -->

            <div class="card" style="height: 90px ;border-radius: 20px"><!-- 刑事案件受理数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件受理数</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件受理数 结束-->

            <div class="card" style="height: 90px ;margin-top:10px;border-radius: 20px"><!-- 刑事案件平均移送起诉天数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件平均移送起诉天数</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件平均移送起诉天数 结束-->

            <div class="card" style="height: 90px ;margin-top:10px;border-radius: 20px"><!-- 行政案件受理数 -->
              <div style="font-size: 16px; text-align: center;">行政案件受理数</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 行政案件受理数 结束-->

            <div class="card" style="height: 90px ;margin-top:10px;border-radius: 20px"><!-- 行政案件平均结案天数 -->
              <div style="font-size: 16px; text-align: center;">行政案件平均结案天数</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 行政案件平均结案天数 结束-->

          </div><!-- 左侧 结束 -->

          <div style="width: 82% ;margin-left: 10px"><!-- 右侧 -->

            <div id="ec-ajbl"
                 style="height: 400px; ajustify-content: center ; align-items: center; border-radius: 20px;padding: 20px; "></div>


          </div><!-- 右侧 结束 -->
        </div><!-- 标题外内容 结束 -->

      </div><!-- 案件办理情况 结束 -->

      <div class="card" style="line-height: 30px; margin-top: 10px"><!-- 执法办案积分情况 -->
        <div style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">案件积分情况</div><!-- 标题 -->
        <div style=""><!-- 标题外内容 -->
          <div
              style="height: 100px;width: auto; padding: 10px;display: flex;align-items: center;justify-content: center ">
            <!-- 上侧 -->

            <div class="card" style="height: 90px ;width: 16%; border-radius: 20px"><!-- 刑事案件积分 -->
              <div style="font-size: 16px; text-align: center;">刑事案件积分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件积分 结束-->

            <div class="card" style="height: 90px ;width: 16%; margin-left:10px;border-radius: 20px"><!-- 刑事案件数量分数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件数量分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件数量分数 结束-->

            <div class="card" style="height: 90px ;width: 16%;margin-left:10px;border-radius: 20px"><!-- 刑事案件效率分数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件效率分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件效率分数 结束-->

            <div class="card" style="height: 90px ;width: 16%;margin-left:10px;border-radius: 20px"><!-- 刑事案件质量分数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件质量分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件质量分数 结束-->

          </div><!-- 上侧 结束 -->

          <div
              style="height: 100px;width: auto; padding: 10px;display: flex;align-items: center;justify-content: center ">
            <!-- 中间 -->

            <div class="card" style="height: 90px ;width: 16%; border-radius: 20px"><!-- 刑事案件积分 -->
              <div style="font-size: 16px; text-align: center;">刑事案件积分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件积分 结束-->

            <div class="card" style="height: 90px ;width: 16%; margin-left:10px;border-radius: 20px"><!-- 刑事案件数量分数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件数量分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件数量分数 结束-->

            <div class="card" style="height: 90px ;width: 16%;margin-left:10px;border-radius: 20px"><!-- 刑事案件效率分数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件效率分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件效率分数 结束-->

            <div class="card" style="height: 90px ;width: 16%;margin-left:10px;border-radius: 20px"><!-- 刑事案件质量分数 -->
              <div style="font-size: 16px; text-align: center;">刑事案件质量分</div>
              <div style="font-size: 36px; font-weight: bold; text-align: center;vertical-align: middle">
                {{ data.zfda.xsajsls }}
              </div>
            </div><!-- 刑事案件质量分数 结束-->

          </div><!-- 中间 结束 -->
          <div style="width: auto ;margin-left: 10px"><!-- 底部 -->

            <div id="ec-jfqk"
                 style="height: 400px; ajustify-content: center ; align-items: center; border-radius: 20px;padding: 20px; "></div>


          </div><!-- 底部 结束 -->
        </div><!-- 标题外内容 结束 -->

      </div><!-- 执法办案积分情况 结束 -->

      <!-- 第二行 -->
      <div style="display: flex ;margin-top:5px">
        <!--消息-->
        <div class="card" style="flex: 50%">
          <div style="font-size: 17px; font-weight: bold; padding: 10px 10px 20px 10px">消息通知</div>

        </div>

      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import request from "@/utils/request";
import {ElMessage} from "element-plus";
import * as echarts from "echarts";
import "echarts/theme/walden";


const showEcharts = () => {
  ShowAJQK();
  ShowJFQK();
}


const ShowAJQK = () => {

  const myChart = echarts.init(document.getElementById("ec-ajbl"),"walden");

  let option = {
    title: {},
    tooltip: {},
    legend: {//图例
      left: 'center',
      top: 'bottom',
      data: ['刑事案件受理数', '刑事案件平均移送起诉天数', '行政案件受理数', '行政案件平均结案天数']
    },
    xAxis: {
      data: ['1月', '2月', '3月']
    },
    yAxis: {},
    series: [
      {
        name: '刑事案件受理数',
        type: 'bar',
        data: [5, 10, 15],
        label: {
          show: true
        }
      }, {
        name: '刑事案件平均移送起诉天数',
        type: 'line',
        data: [5, 10, 15],
        label: {
          show: true
        }
      }, {
        name: '行政案件受理数',
        type: 'bar',
        data: [15, 110, 115],
        label: {
          show: true
        }
      }, {
        name: '行政案件平均结案天数',
        type: 'line',
        data: [15, 110, 115],
        label: {
          show: true
        }
      }
    ]

  };

  myChart.setOption(option);


}

const ShowJFQK = () => {
  const myChart = echarts.init(document.getElementById("ec-jfqk"));
  let option = {
    title: {},
    tooltip: {},
    legend: {//图例
      left: 'center',
      top: 'bottom',
      data: ['刑事案件受理数', '刑事案件平均移送起诉天数', '行政案件受理数', '行政案件平均结案天数']
    },
    xAxis: {
      data: ['1月', '2月', '3月']
    },
    yAxis: {},
    series: [
      {
        name: '刑事案件受理数',
        type: 'bar',
        data: [5, 10, 15]
      }, {
        name: '刑事案件平均移送起诉天数',
        type: 'line',
        data: [5, 10, 15]
      }, {
        name: '行政案件受理数',
        type: 'bar',
        data: [15, 110, 115]
      }, {
        name: '行政案件平均结案天数',
        type: 'line',
        data: [15, 110, 115]
      }
    ]

  };

  myChart.setOption(option);


}

const data = reactive({
  user: JSON.parse(localStorage.getItem('system-user') || '{}'),
  zfda: {
    xzajsls: "---",
    xsajsls: "---",
  }

})

const loadNotice = () => {
  let user = JSON.parse(localStorage.getItem('system-user') || '{}')
  request.get('/notice/selectAll/userSF/' + user.userSF + '/userDW1/' + user.userDW1 + '/userDW2/' + user.userDW2 + '/userDW3/' + user.userDW3).then(res => {
    if (res.code === '200') {
      data.noticeData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}


loadNotice()


onMounted(
    () => {
      showEcharts();

    }
);
</script>