package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "attendance_logs",
       uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "log_date"}))
public class AttendanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private LocalDate logDate;

    private LocalDateTime inTime;

    private LocalDateTime outTime;

    private LocalDateTime createdAt = LocalDateTime.now();
}
