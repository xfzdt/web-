package cn.edu.sdu.java.server.controllers;

import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.services.VolunteerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/volunteer")
public class VolunteerController {
    private final VolunteerService volunteerService;

    public VolunteerController(VolunteerService volunteerService) {
        this.volunteerService = volunteerService;
    }

    @PostMapping("/activitySave")
    public DataResponse activitySave(@Valid @RequestBody DataRequest dataRequest) {
        return volunteerService.activitySave(dataRequest);
    }

    @PostMapping("/getActivityList")
    public DataResponse getActivityList(@Valid @RequestBody DataRequest dataRequest) {
        return volunteerService.getActivityList(dataRequest);
    }

    @PostMapping("/addDuration")
    public DataResponse addDuration(@Valid @RequestBody DataRequest dataRequest) {
        return volunteerService.addDuration(dataRequest);
    }

    @PostMapping("/getDurationByPerson")
    public DataResponse getDurationByPerson(@Valid @RequestBody DataRequest dataRequest) {
        return volunteerService.getDurationByPerson(dataRequest);
    }
}
