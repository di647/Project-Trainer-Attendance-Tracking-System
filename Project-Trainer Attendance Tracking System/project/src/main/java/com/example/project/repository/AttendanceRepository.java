// package com.example.demo.repository;

// public class AttendanceRepository {
    
// }


package com.example.project.repository;

import com.example.project.model.AttendanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendanceRepository extends JpaRepository<AttendanceLog, Long> {
}


