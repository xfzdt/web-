<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">荣誉审核</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-table :data="list" style="width:100%">
        <el-table-column prop="id" label="审核ID" width="100" />
        <el-table-column label="人员ID" width="120">
          <template #default="{ row }">{{ row.honor?.personId }}</template>
        </el-table-column>
        <el-table-column label="标题">
          <template #default="{ row }">{{ row.honor?.title }}</template>
        </el-table-column>
        <el-table-column label="颁发时间" width="160">
          <template #default="{ row }">{{ row.honor?.awardTime }}</template>
        </el-table-column>
        <el-table-column label="说明">
          <template #default="{ row }">{{ row.honor?.description }}</template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="success" size="small" @click="doReview(row.honor.id, 'APPROVED')">通过</el-button>
            <el-button type="danger" size="small" @click="doReview(row.honor.id, 'REJECTED')">拒绝</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { getReviewList, reviewHonor } from '~/services/honorServ'

export default defineComponent({
  data: () => ({
    list: [] as any[],
  }),
  async created() {
    await this.loadList()
  },
  methods: {
    async loadList() {
      const res = await getReviewList({})
      if (res && res.code === 0) {
        this.list = res.data || []
      } else {
        this.list = []
      }
    },
    async doReview(honorId: number, status: string) {
      const confirmMsg = status === 'APPROVED' ? '确定通过该荣誉？' : '确定拒绝该荣誉？'
      if (!confirm(confirmMsg)) return
      const res = await reviewHonor({ honorId, status, remark: '' })
      if (res && res.code === 0) {
        this.$message.success('操作成功')
        await this.loadList()
      } else {
        this.$message.error('操作失败：' + (res?.msg || '未知错误'))
      }
    }
  }
})
</script>
