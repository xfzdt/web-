<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">荣誉查询</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-form :model="queryForm" label-width="80px" style="margin-bottom: 20px">
        <el-form-item label="人员ID">
          <el-input-number v-model="queryForm.personId" :min="0" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="query">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="list" style="width:100%">
        <el-table-column prop="personId" label="人员ID" width="120" />
        <el-table-column prop="title" label="荣誉标题" />
        <el-table-column prop="awardTime" label="颁发时间" width="150" />
        <el-table-column prop="description" label="说明" />
      </el-table>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { getHonorList } from '~/services/honorServ'

export default defineComponent({
  data: () => ({
    queryForm: {
      personId: null as number | null
    },
    list: [] as any[]
  }),
  methods: {
    async query() {
      try {
        const res = await getHonorList({ personId: this.queryForm.personId })
        if (res && res.code === 0 && res.data) {
          this.list = res.data
        } else {
          this.list = []
        }
      } catch (e) {
        this.list = []
      }
    }
  }
})
</script>
