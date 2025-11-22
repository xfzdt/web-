<template>
  <div class="base_form">
    <!-- 头部区域 页面标题 -->
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">学院管理</div>
    </div>
    <!-- 查询区域 -->
    <div class="base_query_oneLine" style="width: 97%">
      <!-- 左边操作按钮组 -->
      <div class="query_left">
        <button class="commButton" @click="addItem()">添加</button>
      </div>
      <!-- 右边查询组 -->
      <div class="query_right">
        <span style="margin-top: 5px">学院名称</span>
        <input type="text" v-model="deptName" style="margin-left: 10px; width: 230px" />
        <button style="margin-left: 5px" class="commButton" @click="query()">查询</button>
      </div>
    </div>
    <!-- 学院数据表格区域 -->
    <div class="table_center" style="margin-top: 5px">
      <table class="content">
        <tr class="table_th">
          <td>序号</td>
          <td>学院代码</td>
          <td>学院名称</td>
          <td>描述</td>
          <td>操作</td>
        </tr>
        <tr v-for="(item, index) in departmentList" :key="item.deptId">
          <td>{{ index + 1 }}</td>
          <td>{{ item.deptCode }}</td>
          <td>{{ item.deptName }}</td>
          <td>{{ item.description || '-' }}</td>
          <td>
            <button class="table_edit_button" @click="editItem(item)">编辑</button>
            <button class="table_delete_button" @click="deleteItem(item.deptId)">删除</button>
          </td>
        </tr>
      </table>
    </div>
    
    <!-- 学院编辑对话框 -->
    <div id="deptDialog" class="dialog" v-show="dialogVisible">
      <div class="dialog_header">
        <div class="dialog_title">{{ dialogTitle }}</div>
        <button class="dialog_close" @click="closeDialog">×</button>
      </div>
      <div class="dialog_content">
        <table class="form_table">
          <tr>
            <td class="form_label">学院代码：</td>
            <td class="form_value">
              <input type="text" v-model="form.deptCode" style="width: 200px" />
            </td>
          </tr>
          <tr>
            <td class="form_label">学院名称：</td>
            <td class="form_value">
              <input type="text" v-model="form.deptName" style="width: 200px" />
            </td>
          </tr>
          <tr>
            <td class="form_label">描述：</td>
            <td class="form_value">
              <textarea v-model="form.description" style="width: 200px; height: 100px"></textarea>
            </td>
          </tr>
        </table>
      </div>
      <div class="dialog_footer">
        <button class="commButton" @click="closeDialog">取消</button>
        <button class="commButton" @click="submit()">确定</button>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from "vue";
import { 
  getDepartmentList, 
  departmentDelete, 
  departmentSave 
} from "~/services/systemServ";
import { type DepartmentItem } from "~/models/general";
import { message, messageConform } from "~/tools/messageBox";

export default defineComponent({
  data: () => ({
    deptName: "",
    departmentList: [] as DepartmentItem[],
    dialogVisible: false,
    dialogTitle: "",
    form: {} as DepartmentItem,
    editType: 0 // 0: 添加, 1: 编辑
  }),
  created() {
    this.query();
  },
  methods: {
    // 查询请求
    async query() {
      const list = await getDepartmentList();
      if (this.deptName) {
        this.departmentList = list.filter(item => 
          item.deptName.includes(this.deptName)
        );
      } else {
        this.departmentList = list;
      }
    },
    // 添加学院
    addItem() {
      this.form = {} as DepartmentItem;
      this.dialogTitle = "添加学院";
      this.editType = 0;
      this.dialogVisible = true;
    },
    // 编辑学院
    editItem(item: DepartmentItem) {
      this.form = { ...item };
      this.dialogTitle = "编辑学院";
      this.editType = 1;
      this.dialogVisible = true;
    },
    // 删除学院
    async deleteItem(deptId: number) {
      const result = await messageConform("确认删除该学院吗？");
      if (!result) return;
      
      const res = await departmentDelete(deptId);
      if (res.code === 0) {
        message(this, "删除成功");
        this.query();
      } else {
        message(this, res.msg);
      }
    },
    // 关闭对话框
    closeDialog() {
      this.dialogVisible = false;
    },
    // 提交表单
    async submit() {
      // 表单验证
      if (!this.form.deptCode || !this.form.deptName) {
        message(this, "学院代码和学院名称不能为空");
        return;
      }
      
      const res = await departmentSave(this.form);
      if (res.code === 0) {
        message(this, this.editType === 0 ? "添加成功" : "编辑成功");
        this.closeDialog();
        this.query();
      } else {
        message(this, res.msg);
      }
    }
  }
});
</script>

<style scoped>
/* 样式定义 */
.base_form {
  width: 100%;
  height: 100%;
  padding: 20px;
  background-color: #fff;
}

.base_header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.blue_column {
  width: 4px;
  height: 24px;
  background-color: #1890ff;
  margin-right: 10px;
}

.base_title {
  font-size: 18px;
  font-weight: bold;
  color: #333;
}

.base_query_oneLine {
  display: flex;
  justify-content: space-between;
  margin-bottom: 15px;
}

.query_left {
  display: flex;
  gap: 10px;
}

.query_right {
  display: flex;
  align-items: center;
  gap: 5px;
}

.commButton {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 5px 15px;
  cursor: pointer;
  border-radius: 3px;
}

.commButton:hover {
  background-color: #40a9ff;
}

.table_center {
  width: 100%;
  overflow-x: auto;
}

.content {
  width: 100%;
  border-collapse: collapse;
}

.table_th {
  background-color: #f2f2f2;
}

.table_th td {
  padding: 10px;
  text-align: left;
  border: 1px solid #e8e8e8;
  font-weight: bold;
}

td {
  padding: 10px;
  border: 1px solid #e8e8e8;
}

.table_edit_button {
  background-color: #52c41a;
  color: white;
  border: none;
  padding: 3px 10px;
  cursor: pointer;
  margin-right: 5px;
  border-radius: 3px;
}

.table_delete_button {
  background-color: #ff4d4f;
  color: white;
  border: none;
  padding: 3px 10px;
  cursor: pointer;
  border-radius: 3px;
}

/* 对话框样式 */
.dialog {
  position: fixed;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 500px;
  background-color: white;
  border-radius: 5px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  z-index: 1000;
}

.dialog_header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px;
  border-bottom: 1px solid #e8e8e8;
}

.dialog_title {
  font-size: 16px;
  font-weight: bold;
}

.dialog_close {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.dialog_content {
  padding: 20px;
}

.form_table {
  width: 100%;
}

.form_label {
  text-align: right;
  padding: 10px;
  width: 100px;
}

.form_value {
  padding: 10px;
}

.dialog_footer {
  display: flex;
  justify-content: flex-end;
  padding: 15px;
  border-top: 1px solid #e8e8e8;
  gap: 10px;
}
</style>