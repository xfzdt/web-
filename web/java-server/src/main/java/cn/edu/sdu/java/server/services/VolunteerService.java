package cn.edu.sdu.java.server.services;

import cn.edu.sdu.java.server.models.Activity;
import cn.edu.sdu.java.server.models.DurationRecord;
import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.repositorys.ActivityRepository;
import cn.edu.sdu.java.server.repositorys.DurationRecordRepository;
import cn.edu.sdu.java.server.util.CommonMethod;
import cn.edu.sdu.java.server.util.DateTimeTool;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class VolunteerService {
    private final ActivityRepository activityRepository;
    private final DurationRecordRepository durationRecordRepository;

    public VolunteerService(ActivityRepository activityRepository, DurationRecordRepository durationRecordRepository) {
        this.activityRepository = activityRepository;
        this.durationRecordRepository = durationRecordRepository;
    }

    public DataResponse activitySave(DataRequest dataRequest) {
        Integer id = dataRequest.getInteger("id");
        Activity a = null;
        if (id != null && id > 0) {
            Optional<Activity> op = activityRepository.findById(id);
            if (op.isPresent()) a = op.get();
        }
        if (a == null) {
            a = new Activity();
            a.setCreateTime(DateTimeTool.parseDateTime(new java.util.Date()));
        }
        a.setTitle(dataRequest.getString("title"));
        a.setContent(dataRequest.getString("content"));
        a.setLocation(dataRequest.getString("location"));
        a.setStartTime(dataRequest.getString("startTime"));
        a.setEndTime(dataRequest.getString("endTime"));
        a.setOrganizerId(dataRequest.getInteger("organizerId"));
        a.setMaxParticipants(dataRequest.getInteger("maxParticipants"));
        activityRepository.save(a);
        return CommonMethod.getReturnMessageOK();
    }

    public DataResponse getActivityList(DataRequest dataRequest) {
        List<Activity> list = activityRepository.findAll();
        return CommonMethod.getReturnData(list);
    }

    public DataResponse addDuration(DataRequest dataRequest) {
        DurationRecord dr = new DurationRecord();
        dr.setPersonId(dataRequest.getInteger("personId"));
        dr.setActivityId(dataRequest.getInteger("activityId"));
        dr.setHours(dataRequest.getDouble("hours"));
        dr.setRecordDate(dataRequest.getString("recordDate"));
        dr.setRemark(dataRequest.getString("remark"));
        dr.setCreateTime(DateTimeTool.parseDateTime(new java.util.Date()));
        durationRecordRepository.save(dr);
        return CommonMethod.getReturnMessageOK();
    }

    public DataResponse getDurationByPerson(DataRequest dataRequest) {
        Integer personId = dataRequest.getInteger("personId");
        List<DurationRecord> list = durationRecordRepository.findByPersonId(personId);
        return CommonMethod.getReturnData(list);
    }
}
