import { generalRequest } from "~/services/genServ";
import { type DataResponse } from "~/models/general";

// 发布或修改活动
export function activitySave(data: Object): Promise<DataResponse> {
    return generalRequest("/api/volunteer/activitySave", data) as Promise<DataResponse>;
}

// 获取活动列表
export function getActivityList(): Promise<any> {
    return generalRequest("/api/volunteer/getActivityList", null);
}

// 新增时长记录
export function addDuration(data: Object): Promise<DataResponse> {
    return generalRequest("/api/volunteer/addDuration", data) as Promise<DataResponse>;
}

// 查询某人时长记录
export function getDurationByPerson(data: Object): Promise<DataResponse> {
    return generalRequest("/api/volunteer/getDurationByPerson", data) as Promise<DataResponse>;
}
