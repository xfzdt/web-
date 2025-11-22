<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">学生信息</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <table class="content">
        <tr>
          <td colspan="1" style="text-align: right">学号</td>
          <td colspan="1">
            <input v-model="form.num" style="width: 97%" @blur="onNumBlur" />
            <span v-if="numError" style="color: red; font-size: 12px;">{{ numError }}</span>
          </td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">姓名</td>
          <td colspan="1"><input v-model="form.name" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">学院</td>
          <td colspan="1"><input v-model="form.dept" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">专业</td>
          <td colspan="1"><input v-model="form.major" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">班级</td>
          <td colspan="1">
            <input v-model="form.className" style="width: 97%" />
          </td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">证件号码</td>
          <td colspan="1"><input v-model="form.card" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">性别</td>
          <td colspan="1">
            <select class="commInput" v-model="form.gender" style="width: 97%">
              <option value="0">请选择...</option>
              <option v-for="item in genderList" :key="item.value" :value="item.value">
                {{ item.title }}
              </option>
            </select>
          </td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">出生日期</td>
          <td colspan="1">
            <el-date-picker v-model="birthday" type="date" style="width: 100%" placeholder="选择出生日期" />
          </td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">邮箱</td>
          <td colspan="1"><input v-model="form.email" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">电话</td>
          <td colspan="1"><input v-model="form.phone" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">地址</td>
          <td colspan="1">
            <input v-model="form.address" style="width: 97%" />
          </td>
        </tr>
        <tr>
          <td colspan="2">
            <button class="commButton" @click="submit" :disabled="submitting">{{ submitting ? '提交中...' : '提交' }}</button>
          </td>
        </tr>
      </table>
    </div>
  </div>
</template>
<script lang="ts">
import { getDictionaryOptionItemList } from "~/services/systemServ";
import { getStudentInfo, studentEditSave, checkStudentNumExists } from "~/services/personServ";
import { defineComponent } from "vue";
import router from "~/router";
import { type OptionItem, type StudentItem } from "~/models/general";
import { getOptionItem } from "~/tools/comMethod";
import { formatDate } from "~/tools/comMethod";

export default defineComponent({
  //数据
  data: () => ({
    valid: false,
    personId: null as number | null,
    form: { gender: '0' } as StudentItem, // 初始化为空字符串或默认值
    birthday: new Date(),
    gender: { value: '0' } as OptionItem, // 默认选择未选择
    genderList: [] as OptionItem[],
    nameRules: [],
    emailRules: [],
    numError: '',
    submitting: false,
  }),
  //页面加载方法, 获取性别选择列表,获取学生信息,注意async和await的使用
  async created() {
    //获取获取路由参数,上一个页面传过来的学生id
    const res = this.$route.query.personId;
    if (res != null) {
      this.personId = parseInt(res.toString());
    }
    this.genderList = await getDictionaryOptionItemList("XBM");
    if (this.personId != null) {
      this.form = await getStudentInfo(this.personId);
      this.birthday = new Date(this.form.birthday);
      this.gender = getOptionItem(this.genderList, this.form.gender);
    }
  },
  methods: {
    // 检查学号是否已存在
    async checkNumUnique() {
      if (!this.form.num) {
        this.numError = '学号不能为空';
        return false;
      }
      
      const res = await checkStudentNumExists(this.form.num, this.personId);
      if (res.code === 0 && res.data.exists) {
        this.numError = '学号已存在，请使用其他学号';
        return false;
      }
      
      this.numError = '';
      return true;
    },
    
    // 学号输入框失去焦点时检查
    async onNumBlur() {
      if (this.form.num) {
        await this.checkNumUnique();
      } else {
        this.numError = '';
      }
    },
    
    //提交表单
    async submit() {
      if (this.submitting) return;
      
      // 检查学号唯一性
      const isNumUnique = await this.checkNumUnique();
      if (!isNumUnique) {
        alert(this.numError);
        return;
      }
      
      // 表单基本验证
      if (!this.form.num) {
        alert('学号不能为空');
        return;
      }
      if (!this.form.name) {
        alert('姓名不能为空');
        return;
      }
      
      // 设置性别值
      this.form.gender = this.gender.value || '0';
      this.form.birthday = formatDate(this.birthday);
      
      this.submitting = true;
      try {
        // 确保personId在提交时是正确的类型
        const submitPersonId = this.personId === null || this.personId === undefined ? null : Number(this.personId);
        console.log('提交的学生信息:', this.form);
        console.log('当前personId:', submitPersonId);
        
        const res = await studentEditSave(submitPersonId, this.form);
        console.log('提交结果:', res);
        
        if (res.code == 0) {
          alert('保存成功');
          router.push({ path: "/Student" });
        } else {
          // 特别处理学号已存在的情况，提供更明确的提示
          if (res.msg && res.msg.includes('学号已经存在')) {
            alert(res.msg + '，请尝试使用其他学号或先查询该学号的学生信息。');
          } else {
            alert(`保存失败: ${res.msg || '未知错误'}`);
          }
        }
      } catch (error) {
        console.error('保存学生信息时出错:', error);
        alert('操作失败，请检查网络连接或稍后重试');
      } finally {
        this.submitting = false;
      }
    },
  },
});
</script>
