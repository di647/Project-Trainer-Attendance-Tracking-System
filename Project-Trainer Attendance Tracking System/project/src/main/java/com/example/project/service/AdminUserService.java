// package com.example.project.service;

// public class AdminUserService {
    
// }


// package com.examly.springapp.service;

// import com.examly.springapp.model.AdminUser;

// import java.util.List;

// public interface AdminUserService {
//     AdminUser saveAdmin(AdminUser adminUser);
//     AdminUser getAdminById(Long id);
//     AdminUser updateAdmin(Long id, AdminUser adminUser);
//     List<AdminUser> getAllAdmins();
// }


package com.example.project.service;

import com.example.project.model.AdminUser;

import java.util.List;

public interface AdminUserService {

    AdminUser saveAdmin(AdminUser adminUser);

    AdminUser getAdminById(Long id);

    AdminUser updateAdmin(Long id, AdminUser adminUser);

    List<AdminUser> getAllAdmins();
}
