<template>
  <div class="base_form">
    <div class="base_header">
      <div class="blue_column"></div>
      <div class="base_title">活动发布</div>
    </div>
    <div class="form-div" style="margin-top: 5px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="标题">
          <el-input v-model="form.title" />
        </el-form-item>

        <el-form-item label="地点">
          <el-input v-model="form.location" />
        </el-form-item>

        <el-form-item label="开始时间">
          <el-date-picker v-model="form.startTime" type="datetime" placeholder="选择开始时间" style="width:100%" />
        </el-form-item>

        <el-form-item label="结束时间">
          <el-date-picker v-model="form.endTime" type="datetime" placeholder="选择结束时间" style="width:100%" />
        </el-form-item>

        <el-form-item label="最大人数">
          <el-input-number v-model="form.maxParticipants" :min="0" />
        </el-form-item>

        <el-form-item label="内容">
          <el-input type="textarea" v-model="form.content" rows="6" />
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
import { activitySave } from '~/services/volunteerServ'
import { useAppStore } from '~/stores/app'

export default defineComponent({
  data: () => ({
    form: {
      id: null as number | null,
      title: '',
      content: '',
      location: '',
      startTime: '' as any,
      endTime: '' as any,
      organizerId: null as number | null,
      maxParticipants: 0,
    }
  }),
  methods: {
    async submit() {
      // basic validation
      if (!this.form.title || this.form.title.trim().length === 0) {
        this.$message.warning('请填写活动标题');
        return;
      }

      const store = useAppStore();
      const payload: any = { ...this.form };
      // ensure organizerId is set from current user if missing
      if (!payload.organizerId && store.userInfo && store.userInfo.id) {
        payload.organizerId = store.userInfo.id;
      }
      // format dates to string if Date objects
      try {
        if (payload.startTime && payload.startTime instanceof Date)
          payload.startTime = payload.startTime.toISOString().replace('T', ' ').substring(0, 19);
        if (payload.endTime && payload.endTime instanceof Date)
          payload.endTime = payload.endTime.toISOString().replace('T', ' ').substring(0, 19);

        const res = await activitySave(payload);
        if (res && res.code === 0) {
          this.$message.success('保存成功');
          this.$router.push({ path: '/MainPage' });
        } else if (res) {
          this.$message.error('保存失败：' + (res.msg || '未知错误'));
        } else {
          this.$message.error('保存失败：服务器未返回有效响应');
        }
      } catch (err: any) {
        console.error('activitySave error', err);
        const msg = err?.response?.data?.msg || err?.message || String(err);
        this.$message.error('请求出错：' + msg);
      }
    },
    back() {
      this.$router.back()
    }
  }
})
</script>
