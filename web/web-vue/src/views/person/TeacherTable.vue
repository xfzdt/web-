<template>
  <!-- 这个显示表单区域 -->
  <div class="base_form">
    <!-- 头部区域 页面标题 -->
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">教师管理</div>
    </div>
    <!-- 查询区域 -->
    <div class="base_query_oneLine" style="width: 97%">
      <!-- 左边操作按钮组 -->
      <div class="query_left">
        <el-button class="commButton" @click="addItem()">添加</el-button>
      </div>
      <!-- 右边查询组 -->
      <div class="query_right">
        <el-input v-model="numName">工号或姓名</el-input>
        <el-button class="commButton" @click="doQuery()">查询</el-button>
        <el-button class="commButton" @click="refreshData()">刷新</el-button>
      </div>
    </div>
    <!-- 教师数据表格区域  基于el-table ,可方便实现分页数据展现-->
    <div class="table-content">
      <el-table :data="dataList" :header-cell-style="{
        color: '#2E2E2E',
        fontSize: '10px',
        fontWeight: '400',
        background: 'rgb(242,242,242)',
      }" :row-style="{ height: '10px' }" :cell-style="{ padding: '2px' }" style="width: 100%">
        <el-table-column label="序号" fixed="left" width="50" color="black">
          <template v-slot="scope">
            {{ scope.$index + 1 }}
          </template>
        </el-table-column>
        <el-table-column label="工号" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ scope.row.person.num }}
          </template>
        </el-table-column>
        <el-table-column label="姓名" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ scope.row.person.name }}
          </template>
        </el-table-column>
        <el-table-column label="院系" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ scope.row.person.dept }}
          </template>
        </el-table-column>
        <el-table-column label="职称" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ scope.row.title }}
          </template>
        </el-table-column>
        <el-table-column label="学位" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ scope.row.degree }}
          </template>
        </el-table-column>
        <el-table-column label="证件号码" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ scope.row.person.card }}
          </template>
        </el-table-column>
        <el-table-column label="性别" color="black" align="center" width="100">
          <template v-slot="scope">
            {{ formatGender(scope.row) }}
          </template>
        </el-table-column>
        <el-table-column label="出生日期" color="black" align="center">
          <template v-slot="scope">
            {{ scope.row.person.birthday }}
          </template>
        </el-table-column>
        <el-table-column label="邮箱" color="black" align="center">
          <template v-slot="scope">
            {{ scope.row.person.email }}
          </template>
        </el-table-column>
        <el-table-column label="电话" color="black" align="center">
          <template v-slot="scope">
            {{ scope.row.person.phone }}
          </template>
        </el-table-column>
        <el-table-column label="地址" color="black" align="center">
          <template v-slot="scope">
            {{ scope.row.person.address }}
          </template>
        </el-table-column>
        <el-table-column label="操作" color="black" align="center" width="260">
          <template v-slot="scope">
            <el-button class="commButton" @click="editItem(scope.row.personId)">编辑</el-button>
            <el-button class="commButton" @click="deleteItem(scope.row.personId)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <!-- 分页区域 -->
    <div class="pagin">
      <el-pagination background style="margin-top: 15px" :total="pagination.dataTotal"
        :current-page="pagination.currentPage" :page-size="pagination.pageSize" @current-change="handleChangePage"
        layout="total, prev, pager, next, jumper" />
    </div>
  </div>
</template>
<script lang="ts">
import { defineComponent } from "vue";
import { getTeacherPageData, teacherDelete } from "~/services/teachingServ";

import { type TeacherItem } from "~/models/general";
import { message, messageConform } from "~/tools/messageBox";
import router from "~/router";

export default defineComponent({
  //数据
  data: () => ({
    numName: "",
    dataList: [] as TeacherItem[],
    pagination: {
      currentPage: 1,
      pageSize: 10,
      dataTotal: 0
    },
  }),
  created() {
    this.getDataPage();
  },
  methods: {
    // 查询
    doQuery() {
      console.log("查询工号或姓名：" + this.numName);
      this.pagination.currentPage = 1;
      this.getDataPage();
    },
    // 分页请求
    handleChangePage(val: number) {
      this.pagination.currentPage = val;
      this.getDataPage();
    },
    // 格式化性别显示
    formatGender(row: TeacherItem) {
      // 调试信息，查看实际数据结构
      if (row.person) {
        console.log('性别字段数据:', { gender: row.person.gender });
      }
      
      // 只处理person对象中的gender字段
      if (row.person && row.person.gender) {
        return row.person.gender === '1' ? '男' : (row.person.gender === '0' ? '女' : '未知');
      }
      // 默认情况
      return '未知';
    },
    
    // 获取分页数据
    async getDataPage() {
      try {
        // 确保pageSize有值
        const pageSize = this.pagination.pageSize || 10;
        console.log('获取教师分页数据，查询参数:', this.numName, '当前页:', this.pagination.currentPage, '每页条数:', pageSize);
        
        // 传递完整的分页参数
        const res = await getTeacherPageData(
          this.numName,
          this.pagination.currentPage,
          pageSize
        );
        
        console.log('API返回结果:', res);
        
        // 检查返回数据结构
        if (res.code === 0 && res.data) {
          // 根据后端返回的数据结构调整
          this.pagination.dataTotal = res.data.total || 0;
          this.pagination.pageSize = res.data.pageSize || pageSize;
          this.dataList = res.data.list || [];
          console.log('设置数据列表，长度:', this.dataList.length);
        } else {
          console.error('API返回错误:', res.msg || '未知错误');
          this.dataList = [];
          this.pagination.dataTotal = 0;
        }
      } catch (error) {
        console.error('获取数据异常:', error);
        this.dataList = [];
        this.pagination.dataTotal = 0;
      }
    },
    //添加教师,跳转到教师信息页面
    addItem() {
      router.push({ path: "/TeacherInfo" });
    },
    //编辑教师,跳转到教师信息页面
    editItem(personId: number) {
      router.push({
        path: "/TeacherInfo",
        query: { personId: personId },
      });
    },
    // 删除教师
    async deleteItem(personId: number) {
      const result = await messageConform("确认删除教师吗?");
      if (!result) {
        return;
      }
      const res = await teacherDelete(personId);
      if (res.code == 0) {
        message(this, "删除成功");
      } else {
        message(this, res.msg);
      }
    },
    // 手动刷新数据
    refreshData() {
      this.numName = "";
      this.pagination.currentPage = 1;
      this.getDataPage();
    }
  },
});
</script>