package cn.edu.sdu.java.server.repositorys;

import cn.edu.sdu.java.server.models.HonorReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HonorReviewRepository extends JpaRepository<HonorReview, Integer> {
    List<HonorReview> findByStatus(String status);
}
