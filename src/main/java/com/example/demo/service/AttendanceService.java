package com.example.demo.service;

import com.example.demo.model.AttendanceLog;
import com.example.demo.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository repo;

    public String markIn(Long userId) {
        LocalDate today = LocalDate.now();

        AttendanceLog log = repo.findByUserIdAndLogDate(userId, today)
                .orElse(null);

        if (log != null && log.getInTime() != null) {
            return "Already marked IN today.";
        }

        if (log == null) {
            log = new AttendanceLog();
            log.setUserId(userId);
            log.setLogDate(today);
            log.setInTime(LocalDateTime.now());
            repo.save(log);
        } else {
            log.setInTime(LocalDateTime.now());
            repo.save(log);
        }

        return "IN marked successfully.";
    }

    public String markOut(Long userId) {
        LocalDate today = LocalDate.now();

        AttendanceLog log = repo.findByUserIdAndLogDate(userId, today)
                .orElse(null);

        if (log == null || log.getInTime() == null) {
            return "Please mark IN first.";
        }

        if (log.getOutTime() != null) {
            return "Already marked OUT today.";
        }

        log.setOutTime(LocalDateTime.now());
        repo.save(log);

        return "OUT marked successfully.";
    }

    public AttendanceLog getTodayLog(Long userId) {
        return repo.findByUserIdAndLogDate(userId, LocalDate.now()).orElse(null);
    }
}
