package com.example.demo.repository;

import com.example.demo.model.AttendanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<AttendanceLog, Long> {

    Optional<AttendanceLog> findByUserIdAndLogDate(Long userId, LocalDate logDate);
}
