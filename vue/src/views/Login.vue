<template>
  <div class="login-container">
    <div class="login-box">
      <div class="login-logo"><img src="@/assets/imgs/logo.png" alt="" style="width: 80px"></div>

      <div style="font-weight: bold; font-size: 20px; text-align: center; margin-bottom: 0px; color: #1450aa">
        鞍山市公安局
      </div>
      <div style="font-weight: bold; font-size: 28px; text-align: center; margin-bottom: 30px; color: #1450aa">执 法 办
        案 积 分 系 统
      </div>
      <el-form :model="data.form" ref="formRef" :rules="data.rules">
        <el-form-item prop="userSF">
          <el-input :prefix-icon="User" size="large" v-model="data.form.userSF" placeholder="请输入身份证号"/>
        </el-form-item>
        <el-form-item prop="userMM">
          <el-input :prefix-icon="Lock" size="large" v-model="data.form.userMM" placeholder="请输入密码" show-password/>
        </el-form-item>

        <el-form-item>
          <el-button size="large" type="primary" style="width: 100%" @click="login">登 录</el-button>
        </el-form-item>
      </el-form>
      <div style="text-align: right;">
        <a href="/register" target="_blank">完整版Windows客户端下载</a>
      </div>
   <!--   <div style="text-align: right;">
        <a href="/register" target="_blank">网页端所需插件下载</a>
      </div>-->
      <br/>
      <div style="font-weight: bold; font-size: 14px; text-align: center; margin-bottom: 0px; ">©2025 Lishan Public
        Security
      </div>
    </div>


    <el-dialog title="系统提示" v-model="data.dialogVisible" :show-close="false" width="40%"
               :close-on-click-modal="false" destroy-on-close>
      <div style="font-size: 16px; line-height: 26px; margin-bottom: 20px; text-align: justify">
        使用本系统时请遵守相关保密制度
      </div>

      <div style="margin-top: 5px; font-size: 16px"></div>
      <template #footer>
    <span class="dialog-footer">
      <el-button type="primary" @click="data.dialogVisible=false">我承诺依法依规使用此系统</el-button>
    </span>
      </template>
    </el-dialog>


  </div>
</template>

<script setup>
import {reactive, ref} from "vue";
import {User, Lock} from "@element-plus/icons-vue";
import request from "@/utils/request";
import {ElMessage} from "element-plus";
import router from "@/router";

const data = reactive({
  dialogVisible: true,
  form: {},
  rules: {
    userSF: [
      {required: true, message: '请输入身份证号', trigger: 'blur'},
    ],
    userMM: [
      {required: true, message: '请输入密码', trigger: 'blur'},
    ],
  }
})

const formRef = ref()

// 点击登录按钮的时候会触发这个方法
const login = () => {
  formRef.value.validate((valid => {
    if (valid) {
      // 调用后台的接口
      request.post('/login', data.form).then(
          res => {

            if (res.code === '200') {
              ElMessage.success("登录成功")
              router.push('/')
              localStorage.setItem('system-user', JSON.stringify(res.data));
            } else {
              ElMessage.error(res.msg)
            }
          }
      )
    }
  })).catch(error => {
    console.error(error)
  })
}

</script>

<style scoped>
.login-container {
  height: 100vh;
  overflow: hidden;
  display: flex;
  justify-content: center;
  align-items: center;
  //background: linear-gradient(to top, #7f7fd5, #86a8e7, #91eae4);
  background-image: url("@/assets/imgs/bg.png");
  background-size: cover;
  background-position: center;
}

.login-box {
  width: 400px;
  padding: 30px 30px;
  border-radius: 5px;
  box-shadow: 0 0 10px rgba(0, 0, 0, .1);
  background-color: rgba(255, 255, 255, .5);
}

.login-logo {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 10px 10px;
}
</style>