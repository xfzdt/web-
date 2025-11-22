package cn.edu.sdu.java.server.controllers;

import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.services.TeacherService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/teacherAdd")
    public DataResponse teacherAdd(@RequestBody DataRequest dataRequest) {
        return teacherService.teacherAdd(dataRequest);
    }

    @PostMapping("/getTeacherList")
    public DataResponse getTeacherList(@RequestBody DataRequest dataRequest) {
        return teacherService.getTeacherList(dataRequest);
    }

    @PostMapping("/teacherDelete")
    public DataResponse teacherDelete(@RequestBody DataRequest dataRequest) {
        return teacherService.teacherDelete(dataRequest);
    }

    @PostMapping("/getTeacherInfo")
    public DataResponse getTeacherInfo(@RequestBody DataRequest dataRequest) {
        return teacherService.getTeacherInfo(dataRequest);
    }

    @PostMapping("/teacherEditSave")
    public DataResponse teacherEditSave(@RequestBody DataRequest dataRequest) {
        return teacherService.teacherEditSave(dataRequest);
    }
    // 在 TeacherController.java 中添加
    @PostMapping("/getTeacherPageData")
    public DataResponse getTeacherPageData(@RequestBody DataRequest dataRequest) {
        return teacherService.getTeacherPageData(dataRequest);
    }

}