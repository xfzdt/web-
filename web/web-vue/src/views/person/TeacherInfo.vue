<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">教师信息</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <table class="content">
        <tr>
          <td colspan="1" style="text-align: right">工号</td>
          <td colspan="1"><input v-model="form.person.num" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">姓名</td>
          <td colspan="1"><input v-model="form.person.name" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">学院</td>
          <td colspan="1"><input v-model="form.person.dept" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">职称</td>
          <td colspan="1"><input v-model="form.title" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">学位</td>
          <td colspan="1"><input v-model="form.degree" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">证件号码</td>
          <td colspan="1"><input v-model="form.person.card" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">性别</td>
          <td colspan="1">
            <select class="commInput" v-model="form.person.gender" style="width: 97%">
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
          <td colspan="1"><input v-model="form.person.email" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">电话</td>
          <td colspan="1"><input v-model="form.person.phone" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="1" style="text-align: right">地址</td>
          <td colspan="1"><input v-model="form.person.address" style="width: 97%" /></td>
        </tr>
        <tr>
          <td colspan="2">
            <button class="commButton" @click="submit">提交</button>
          </td>
        </tr>
      </table>
    </div>
  </div>
</template>
<script lang="ts">
import { getDictionaryOptionItemList } from "~/services/systemServ";
import { getTeacherInfo, teacherEditSave } from "~/services/personServ";
import { defineComponent } from "vue";
import router from "~/router";
import { type OptionItem, type TeacherItem } from "~/models/general";
import { getOptionItem } from "~/tools/comMethod";
import { formatDate } from "~/tools/comMethod";

export default defineComponent({
  //数据
  data: () => ({
    valid: false,
    personId: null as number | null,
    form: {
      person: {
        num: '',
        name: '',
        dept: '',
        card: '',
        gender: '0',
        email: '',
        phone: '',
        address: ''
      },
      title: '',
      degree: ''
    } as TeacherItem,
    birthday: new Date(),
    gender: {} as OptionItem,
    genderList: [] as OptionItem[],
  }),
  //页面加载方法, 获取性别选择列表,获取教师信息,注意async和await的使用
  async created() {
    //获取获取路由参数,上一个页面传过来的教师id
    const res = this.$route.query.personId;
    if (res != null) {
      this.personId = parseInt(res.toString());
    }
    this.genderList = await getDictionaryOptionItemList("XBM");
    if (this.personId != null) {
      this.form = await getTeacherInfo(this.personId);
      this.birthday = new Date(this.form.person.birthday);
      this.gender = getOptionItem(this.genderList, this.form.person.gender);
    }
  },
  methods: {
    //提交表单
    async submit() {
      try {
        this.form.person.birthday = formatDate(this.birthday);
        console.log('提交表单数据:', this.form);
        
        if (this.personId) {
          // 编辑操作
          console.log('执行编辑操作，personId:', this.personId);
          const res = await teacherEditSave(this.personId, this.form);
          console.log('编辑操作返回结果:', res);
          if (res.code === 0) {
            alert('编辑成功');
            router.push({ path: "/Teacher" });
          } else {
            alert('编辑失败: ' + (res.msg || '未知错误'));
          }
        } else {
          // 新增操作
          console.log('执行新增操作');
          const res = await teacherEditSave(this.personId!, this.form);
          console.log('新增操作返回结果:', res);
          if (res.code === 0) {
            alert('添加成功');
            router.push({ path: "/Teacher" });
          } else {
            alert('添加失败: ' + (res.msg || '未知错误'));
          }
        }
      } catch (error) {
        console.error('提交表单异常:', error);
        alert('操作失败，请检查网络或稍后重试');
      }
    },
  },
});
</script>
