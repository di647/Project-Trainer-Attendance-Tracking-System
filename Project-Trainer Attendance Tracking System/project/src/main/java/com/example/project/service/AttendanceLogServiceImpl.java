package com.example.project.service;

import com.example.project.model.AttendanceLog;
import com.example.project.repository.AttendanceLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    private final AttendanceLogRepository repository;

    public AttendanceLogServiceImpl(AttendanceLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public AttendanceLog addAttendanceLog(AttendanceLog log) {
        return repository.save(log);
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog log) {
        AttendanceLog existing = repository.findById(id).orElseThrow();
        existing.setEmployeeCode(log.getEmployeeCode());
        existing.setDate(log.getDate());
        existing.setCheckInTime(log.getCheckInTime());
        existing.setCheckOutTime(log.getCheckOutTime());
        return repository.save(existing);
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        return repository.findAll();
    }
}
