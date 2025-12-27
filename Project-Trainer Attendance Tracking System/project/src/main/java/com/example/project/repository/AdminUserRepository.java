// package com.example.project.repository;

// public class AdminUserRepository {
    
// }
// package com.example.demo.repository;

// public class AdminUserRepository {
    
// }


package com.example.project.repository;

import com.example.project.model.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
}

