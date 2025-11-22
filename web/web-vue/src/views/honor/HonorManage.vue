<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">荣誉录入</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="人员ID">
          <el-input-number v-model="form.personId" :min="1" />
        </el-form-item>

        <el-form-item label="标题">
          <el-input v-model="form.title" />
        </el-form-item>

        <el-form-item label="颁发时间">
          <el-date-picker v-model="form.awardTime" type="date" placeholder="选择颁发时间" style="width:100%" />
        </el-form-item>

        <el-form-item label="说明">
          <el-input type="textarea" v-model="form.description" rows="6" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="submit">保存</el-button>
          <el-button @click="back">返回</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { saveHonor } from '~/services/honorServ'

export default defineComponent({
  data: () => ({
    form: { personId: null as number | null, title: '', description: '', awardTime: '' as any }
  }),
  methods: {
    async submit() {
      const payload = { ...this.form };
      if (payload.awardTime && payload.awardTime instanceof Date) payload.awardTime = payload.awardTime.toISOString().substring(0,10);
      const res = await saveHonor(payload)
      if (res && res.code === 0) {
        this.$message.success('保存成功')
        this.$router.push({ path: '/HonorList' })
      } else {
        this.$message.error('保存失败：' + (res?.msg || '未知错误'))
      }
    },
    back() { this.$router.back() }
  }
})
</script>
