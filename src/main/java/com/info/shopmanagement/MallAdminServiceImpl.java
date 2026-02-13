package com.info.shopmanagement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MallAdminServiceImpl implements MallAdminService {

    @Autowired
    private MallAdminRepository repo;

    @Override
    public MallAdmin saveAdmin(MallAdmin admin) {
        return repo.save(admin);
    }

    @Override
    public List<MallAdmin> getAllAdmins() {
        return repo.findAllByOrderByAdminIdAsc();
    }

    @Override
    public MallAdmin getAdminById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with id " + id));
    }

    @Override
    public MallAdmin updateAdmin(Integer id, MallAdmin admin) {

        MallAdmin existingAdmin = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with id " + id));

        existingAdmin.setName(admin.getName());
        existingAdmin.setEmail(admin.getEmail());
        existingAdmin.setPhone(admin.getPhone());
        existingAdmin.setPassword(admin.getPassword());
        existingAdmin.setRole(admin.getRole());

        return repo.save(existingAdmin);
    }

    @Override
    public void deleteAdmin(Integer id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("Admin not found with id " + id);
        }

        repo.deleteById(id);
    }
}
