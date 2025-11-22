import { generalRequest } from "~/services/genServ";
import {
  type DataResponse,
  type OptionItem,
  type TreeNode,
  type DepartmentItem,
  type MajorItem
} from "~/models/general";
//获取角色选择项列表后台数据请求方法
export async function getRoleOptionItemList(): Promise<OptionItem[]> {
  const res = await generalRequest("/api/base/getRoleOptionItemList", {});
  return res.itemList as OptionItem[];
}
//获取字典选择项列表后台数据请求方法
export async function getDictionaryOptionItemList(
  code: string
): Promise<OptionItem[]> {
  const res = await generalRequest("/api/base/getDictionaryOptionItemList", {
    code: code,
  });
  return res.itemList as OptionItem[];
}
//获取菜单列表数据后台数据请求方法
export async function getMenuTreeNodeList(): Promise<TreeNode[]> {
  const res = await generalRequest("/api/base/getMenuTreeNodeList", {});
  return res as TreeNode[];
}
//菜单删除后台数据请求方法
export async function menuDelete(id: number): Promise<DataResponse> {
  const res = await generalRequest("/api/base/menuDelete", {
    id: id,
  });
  return res as DataResponse;
}
//菜单保存后台数据请求方法
export async function menuSave(
  editType: number,
  node: TreeNode
): Promise<DataResponse> {
  const res = await generalRequest("/api/base/menuSave", {
    editType: editType,
    node: node,
  });
  return res as DataResponse;
}
//获取字典树列表数据后台数据请求方法
export async function getDictionaryTreeNodeList(): Promise<TreeNode[]> {
  const res = await generalRequest("/api/base/getDictionaryTreeNodeList", {});
  return res as TreeNode[];
}
//字典删除后台数据请求方法
export async function dictionaryDelete(id: number): Promise<DataResponse> {
  const res = await generalRequest("/api/base/dictionaryDelete", {
    id: id,
  });
  return res as DataResponse;
}
//字典保存后台数据请求方法
export async function dictionarySave(node: TreeNode): Promise<DataResponse> {
  const res = await generalRequest("/api/base/dictionarySave", node);
  return res as DataResponse;
}

//获取学院列表数据后台数据请求方法
export async function getDepartmentList(): Promise<DepartmentItem[]> {
  const res = await generalRequest("/api/base/getDepartmentList", {});
  return res.data as DepartmentItem[];
}

//学院删除后台数据请求方法
export async function departmentDelete(deptId: number): Promise<DataResponse> {
  const res = await generalRequest("/api/base/departmentDelete", {
    deptId: deptId,
  });
  return res as DataResponse;
}

//学院保存后台数据请求方法
export async function departmentSave(dept: DepartmentItem): Promise<DataResponse> {
  const res = await generalRequest("/api/base/departmentSave", dept);
  return res as DataResponse;
}

//获取专业列表数据后台数据请求方法
export async function getMajorList(deptId?: number): Promise<MajorItem[]> {
  const res = await generalRequest("/api/base/getMajorList", {
    deptId: deptId || null,
  });
  return res.data as MajorItem[];
}

//专业删除后台数据请求方法
export async function majorDelete(majorId: number): Promise<DataResponse> {
  const res = await generalRequest("/api/base/majorDelete", {
    majorId: majorId,
  });
  return res as DataResponse;
}

//专业保存后台数据请求方法
export async function majorSave(major: MajorItem): Promise<DataResponse> {
  const res = await generalRequest("/api/base/majorSave", major);
  return res as DataResponse;
}

//获取学院选择项列表后台数据请求方法
export async function getDepartmentOptionItemList(): Promise<OptionItem[]> {
  const res = await generalRequest("/api/base/getDepartmentOptionItemList", {});
  return res.itemList as OptionItem[];
}

//获取专业选择项列表后台数据请求方法
export async function getMajorOptionItemList(deptId?: number): Promise<OptionItem[]> {
  const res = await generalRequest("/api/base/getMajorOptionItemList", {
    deptId: deptId || null,
  });
  return res.itemList as OptionItem[];
}
