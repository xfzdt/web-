<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">荣誉列表</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-table :data="list" style="width: 100%">
        <el-table-column prop="personId" label="人员ID" width="120" />
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="awardTime" label="颁发时间" width="160" />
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
    list: [] as any[]
  }),
  async created() {
    const res = await getHonorList({})
    if (res && res.code === 0 && res.data) {
      this.list = res.data
    }
  }
})
</script>
