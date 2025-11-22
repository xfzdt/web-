package cn.edu.sdu.java.server.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "duration_record")
public class DurationRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer personId;

    private Integer activityId;

    private Double hours;

    private String recordDate;

    private String remark;

    private String createTime;
}
