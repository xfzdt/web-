package cn.edu.sdu.java.server.repositorys;

import cn.edu.sdu.java.server.models.DurationRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DurationRecordRepository extends JpaRepository<DurationRecord, Integer> {
    List<DurationRecord> findByPersonId(Integer personId);
}
