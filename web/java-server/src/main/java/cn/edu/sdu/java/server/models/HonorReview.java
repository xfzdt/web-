package cn.edu.sdu.java.server.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "honor_review")
public class HonorReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "honor_id")
    private Honor honor;

    private Integer reviewerId;

    private String reviewTime;

    private String status; // PENDING / APPROVED / REJECTED

    private String remark;
}
