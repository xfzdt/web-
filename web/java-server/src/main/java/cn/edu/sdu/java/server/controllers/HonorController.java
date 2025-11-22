package cn.edu.sdu.java.server.controllers;

import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.services.HonorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/honor")
public class HonorController {
    private final HonorService honorService;

    public HonorController(HonorService honorService) {
        this.honorService = honorService;
    }

    @PostMapping("/save")
    public DataResponse saveHonor(@Valid @RequestBody DataRequest dataRequest) {
        return honorService.saveHonor(dataRequest);
    }

    @PostMapping("/list")
    public DataResponse getHonorList(@Valid @RequestBody DataRequest dataRequest) {
        return honorService.getHonorList(dataRequest);
    }

    @PostMapping("/review")
    public DataResponse reviewHonor(@Valid @RequestBody DataRequest dataRequest) {
        return honorService.reviewHonor(dataRequest);
    }

    @PostMapping("/reviewList")
    public DataResponse getReviewList(@Valid @RequestBody DataRequest dataRequest) {
        return honorService.getReviewList(dataRequest);
    }
}
