package cn.edu.sdu.java.server.services;

import cn.edu.sdu.java.server.models.Honor;
import cn.edu.sdu.java.server.models.HonorReview;
import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.repositorys.HonorRepository;
import cn.edu.sdu.java.server.repositorys.HonorReviewRepository;
import cn.edu.sdu.java.server.util.CommonMethod;
import cn.edu.sdu.java.server.util.DateTimeTool;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HonorService {
    private final HonorRepository honorRepository;
    private final HonorReviewRepository honorReviewRepository;

    public HonorService(HonorRepository honorRepository, HonorReviewRepository honorReviewRepository) {
        this.honorRepository = honorRepository;
        this.honorReviewRepository = honorReviewRepository;
    }

    public DataResponse saveHonor(DataRequest dataRequest) {
        Integer id = dataRequest.getInteger("id");
        Honor h = null;
        if (id != null && id > 0) {
            Optional<Honor> op = honorRepository.findById(id);
            if (op.isPresent()) h = op.get();
        }
        if (h == null) {
            h = new Honor();
            h.setCreateTime(DateTimeTool.parseDateTime(new java.util.Date()));
        }
        h.setPersonId(dataRequest.getInteger("personId"));
        h.setTitle(dataRequest.getString("title"));
        h.setDescription(dataRequest.getString("description"));
        h.setAwardTime(dataRequest.getString("awardTime"));
        honorRepository.save(h);
        return CommonMethod.getReturnMessageOK();
    }

    public DataResponse getHonorList(DataRequest dataRequest) {
        Integer personId = dataRequest.getInteger("personId");
        List<Honor> list;
        if (personId != null) list = honorRepository.findByPersonId(personId);
        else list = honorRepository.findAll();
        return CommonMethod.getReturnData(list);
    }

    public DataResponse reviewHonor(DataRequest dataRequest) {
        Integer honorId = dataRequest.getInteger("honorId");
        String status = dataRequest.getString("status");
        String remark = dataRequest.getString("remark");
        Honor h = honorRepository.findById(honorId).orElse(null);
        if (h == null) return CommonMethod.getReturnMessageError("Honor not found");
        HonorReview hr = new HonorReview();
        hr.setHonor(h);
        hr.setReviewerId(CommonMethod.getPersonId());
        hr.setReviewTime(DateTimeTool.parseDateTime(new java.util.Date()));
        hr.setStatus(status);
        hr.setRemark(remark);
        honorReviewRepository.save(hr);
        return CommonMethod.getReturnMessageOK();
    }

    public DataResponse getReviewList(DataRequest dataRequest) {
        String status = dataRequest.getString("status");
        List<HonorReview> list;
        if (status == null || status.isEmpty()) list = honorReviewRepository.findAll();
        else list = honorReviewRepository.findByStatus(status);
        return CommonMethod.getReturnData(list);
    }
}
