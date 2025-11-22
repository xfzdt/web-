<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">时长记录</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="人员ID">
          <el-input-number v-model="form.personId" :min="1" />
        </el-form-item>

        <el-form-item label="活动ID">
          <el-input-number v-model="form.activityId" :min="1" />
        </el-form-item>

        <el-form-item label="时长(小时)">
          <el-input-number v-model="form.hours" :step="0.1" :min="0" />
        </el-form-item>

        <el-form-item label="记录日期">
          <el-date-picker v-model="form.recordDate" type="date" placeholder="选择日期" style="width:100%" />
        </el-form-item>

        <el-form-item label="备注">
          <el-input v-model="form.remark" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="submit">提交</el-button>
          <el-button @click="back">返回</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { addDuration } from '~/services/volunteerServ'

export default defineComponent({
  data: () => ({
    form: { personId: null as number | null, activityId: null as number | null, hours: 0, recordDate: '' as any, remark: '' }
  }),
  methods: {
    async submit() {
      const payload = { ...this.form };
      if (payload.recordDate && payload.recordDate instanceof Date) payload.recordDate = payload.recordDate.toISOString().substring(0,10);
      const res = await addDuration(payload)
      if (res && res.code === 0) {
        this.$message.success('记录已保存')
        this.$router.push({ path: '/MainPage' })
      } else {
        this.$message.error('保存失败：' + (res?.msg || '未知错误'))
      }
    },
    back() { this.$router.back() }
  }
})
</script>
