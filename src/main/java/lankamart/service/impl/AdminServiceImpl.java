package lankamart.service.impl;

import lankamart.dto.AdminDto;
import lankamart.entity.Admin;
import lankamart.repository.AdminRepository;
import lankamart.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {
    private final AdminRepository adminRepository;

    @Autowired
    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public void saveAdmin(AdminDto adminDto) {
        Admin toSave = convertToEntity(adminDto);
        if (toSave.getId() != null) {
            adminRepository.findById(toSave.getId()).ifPresent(existing -> {
                if (toSave.getPassword() == null || toSave.getPassword().isEmpty()) {
                    toSave.setPassword(existing.getPassword());
                }
            });
        }
        adminRepository.save(toSave);
    }

    @Override
    public AdminDto getAdminById(Long adminId) {
        return adminRepository.findById(adminId).map(this::convertToDto).orElse(null);
    }

    @Override
    public List<AdminDto> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAdmin(Long adminId) {
        adminRepository.deleteById(adminId);
    }

    @Override
    public boolean hasAnyAdmin() {
        return adminRepository.count() > 0;
    }

    private AdminDto convertToDto(Admin admin) {
        AdminDto dto = new AdminDto();
        dto.setId(admin.getId());
        dto.setUsername(admin.getUsername());
        dto.setEmail(admin.getEmail());
        dto.setPassword(null);
        return dto;
    }

    private Admin convertToEntity(AdminDto dto) {
        Admin admin = new Admin();
        admin.setId(dto.getId());
        admin.setUsername(dto.getUsername());
        admin.setEmail(dto.getEmail());
        admin.setPassword(dto.getPassword());
        return admin;
    }
}


