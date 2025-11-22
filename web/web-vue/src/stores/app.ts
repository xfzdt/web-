// Utilities
import { PiniaPluginContext, defineStore } from "pinia";
import { userLoginReq } from "../services/userServ";
import { type MenuInfo, type UserInfo, SystemConfig } from "../models/general";
import { getMenuList } from "../services/mainServ";

const defaultNaviList: MenuInfo[] = [];

export const useAppStore = defineStore("app", {
  state: () => ({
    usernameSave: "",
    passwordSave: "",
    remember: false,
    userInfo: {
      loggedIn: false,
      username: "",
      perName: "",
      token: "",
      id: 0,
      role: "",
      password: "",
    } as UserInfo,

    systemConfig: {
      naviList: defaultNaviList,
      showLeftMeun: false,
      leftList: defaultNaviList,
      id: null,
    } as SystemConfig,
  }),
  actions: {
    async login(username: string, password: string): Promise<void> {
      const res = await userLoginReq(username, password);
      this.userInfo = {
        loggedIn: true,
        username: res.username,
        perName: res.perName,
        token: res.token,
        id: res.id,
        role: res.role,
        password: password,
      };
    },
    logout() {
      this.userInfo = {
        loggedIn: false,
        username: "",
        perName: "",
        token: "",
        role: "",
        id: 0,
        password: "",
      };
      this.systemConfig.naviList = [];
    },
    async setNavi() {
      this.systemConfig.naviList = await getMenuList();
      // Append a local "学工管理" menu with 社会实践和荣誉管理子项
      try {
        const studentAffairs = {
          id: 9999,
          name: "StudentAffairs",
          title: "学工管理",
          sList: [
            { id: 99991, name: "ActivityList", title: "活动列表", sList: [] },
            { id: 99992, name: "ActivityManage", title: "发布活动", sList: [] },
            { id: 99993, name: "DurationRecord", title: "时长记录", sList: [] },
            { id: 99994, name: "DurationQuery", title: "时长查询", sList: [] },
            { id: 99995, name: "HonorManage", title: "荣誉录入", sList: [] },
            { id: 99996, name: "HonorQuery", title: "荣誉查询", sList: [] },
            { id: 99997, name: "HonorList", title: "荣誉列表", sList: [] },
          ],
        } as MenuInfo;
        this.systemConfig.naviList.push(studentAffairs);
      } catch (e) {
        // ignore if anything unexpected
      }
      // set initial left list
      if (this.systemConfig.naviList && this.systemConfig.naviList.length > 0) {
        this.systemConfig.leftList = this.systemConfig.naviList[0].sList;
        this.systemConfig.id = this.systemConfig.naviList[0].id;
        this.systemConfig.showLeftMeun = true;
      } else {
        this.systemConfig.leftList = [];
        this.systemConfig.showLeftMeun = false;
        this.systemConfig.id = null;
      }
    },
    saveAccount(username: string, password: string) {
      this.usernameSave = username;
      this.passwordSave = password;
      this.remember = true;
    },
    removeAccount() {
      this.usernameSave = "";
      this.passwordSave = "";
      this.remember = false;
    },
    //选中模块菜单，设置左侧菜单数据
    setLeftList(id: number) {
      let i: number;
      for (i = 0; i < this.systemConfig.naviList.length; i++) {
        if (this.systemConfig.naviList[i].id === id) {
          this.systemConfig.leftList = this.systemConfig.naviList[i].sList;
          this.systemConfig.id = id;
          break;
        }
      }
    },
  },
  persist: {
    storage: localStorage,
    // debug: true,
    // afterRestore: (context: PiniaPluginContext) => {
    //   console.log(context);
    // },
  },
});
