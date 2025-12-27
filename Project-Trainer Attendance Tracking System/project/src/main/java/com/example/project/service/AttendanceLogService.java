package com.example.project.service;

import com.example.project.model.AttendanceLog;
import java.util.List;

public interface AttendanceLogService {
    AttendanceLog addAttendanceLog(AttendanceLog log);
    AttendanceLog updateAttendanceLog(Long id, AttendanceLog log);
    List<AttendanceLog> getAllAttendanceLogs();
}
