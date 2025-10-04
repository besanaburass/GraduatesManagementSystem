package com.example.career.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CareerRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long graduateId;
    private String company;
    private String position;
    private Integer startYear;
    private Integer endYear;
}
