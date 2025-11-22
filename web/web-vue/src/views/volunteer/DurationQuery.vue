<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">时长统计</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-form :model="queryForm" label-width="80px" style="margin-bottom: 20px">
        <el-form-item label="人员ID">
          <el-input-number v-model="queryForm.personId" :min="1" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="query">查询</el-button>
        </el-form-item>
      </el-form>

      <div v-if="statistics">
        <el-statistic title="总时长" :value="statistics.totalHours" />
      </div>

      <el-table :data="list" style="width:100%; margin-top: 20px">
        <el-table-column prop="personId" label="人员ID" width="120" />
        <el-table-column prop="activityId" label="活动ID" width="120" />
        <el-table-column prop="hours" label="时长(小时)" width="150" />
        <el-table-column prop="recordDate" label="记录日期" width="150" />
        <el-table-column prop="remark" label="备注" />
      </el-table>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { getDurationByPerson } from '~/services/volunteerServ'

export default defineComponent({
  data: () => ({
    queryForm: {
      personId: null as number | null
    },
    list: [] as any[],
    statistics: null as any
  }),
  methods: {
    async query() {
      if (!this.queryForm.personId) {
        alert('请输入人员ID')
        return
      }
      try {
        const res = await getDurationByPerson({ personId: this.queryForm.personId })
        if (res && res.code === 0 && res.data) {
          this.list = res.data
          // Calculate total hours
          const total = this.list.reduce((sum, item) => sum + (item.hours || 0), 0)
          this.statistics = { totalHours: total.toFixed(2) }
        } else {
          this.list = []
          this.statistics = null
        }
      } catch (e) {
        this.list = []
        this.statistics = null
      }
    }
  }
})
</script>
