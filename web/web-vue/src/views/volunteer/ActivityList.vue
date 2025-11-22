<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">社会实践活动列表</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <div style="margin-bottom: 10px">
        <el-button type="primary" @click="goToCreate">发布新活动</el-button>
      </div>
      <el-table :data="list" style="width:100%">
        <el-table-column prop="id" label="活动ID" width="100" />
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="location" label="地点" width="150" />
        <el-table-column prop="startTime" label="开始时间" width="180" />
        <el-table-column prop="endTime" label="结束时间" width="180" />
        <el-table-column prop="maxParticipants" label="最大人数" width="100" />
      </el-table>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { getActivityList } from '~/services/volunteerServ'

export default defineComponent({
  data: () => ({
    list: [] as any[]
  }),
  async created() {
    await this.loadList()
  },
  methods: {
    async loadList() {
      try {
        const res = await getActivityList()
        if (res && res.code === 0 && res.data) {
          this.list = res.data
        } else {
          this.list = []
        }
      } catch (e) {
        alert('加载活动列表失败')
        this.list = []
      }
    },
    goToCreate() {
      this.$router.push({ path: '/ActivityManage' })
    }
  }
})
</script>
