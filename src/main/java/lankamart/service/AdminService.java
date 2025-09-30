package lankamart.service;

import lankamart.dto.AdminDto;
import java.util.List;

public interface AdminService {
    void saveAdmin(AdminDto adminDto);
    AdminDto getAdminById(Long adminId);
    List<AdminDto> getAllAdmins();
    void deleteAdmin(Long adminId);
    boolean hasAnyAdmin();
}


