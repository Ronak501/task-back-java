package com.example.demo.controller;

import com.example.demo.model.AttendanceLog;
import com.example.demo.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService service;

    @PostMapping("/in/{userId}")
    public String markIn(@PathVariable("userId") Long userId) {
        return service.markIn(userId);
    }

    @PostMapping("/out/{userId}")
    public String markOut(@PathVariable("userId") Long userId) {
        return service.markOut(userId);
    }

    @GetMapping("/today/{userId}")
    public AttendanceLog getToday(@PathVariable("userId") Long userId) {
        return service.getTodayLog(userId);
    }
}
