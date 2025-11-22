package cn.edu.sdu.java.server.services;

import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;

public interface TeacherService {
    DataResponse teacherAdd(DataRequest dataRequest);
    DataResponse getTeacherList(DataRequest dataRequest);
    DataResponse teacherDelete(DataRequest dataRequest);
    DataResponse getTeacherInfo(DataRequest dataRequest);
    DataResponse teacherEditSave(DataRequest dataRequest);
    // 在 TeacherService.java 接口中添加
    DataResponse getTeacherPageData(DataRequest dataRequest);
}