import { generalRequest } from "~/services/genServ";
import { type DataResponse } from "~/models/general";

export function saveHonor(data: Object): Promise<DataResponse> {
    return generalRequest("/api/honor/save", data) as Promise<DataResponse>;
}

export function getHonorList(data: Object): Promise<any> {
    return generalRequest("/api/honor/list", data);
}
