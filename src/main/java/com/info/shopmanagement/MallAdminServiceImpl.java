package com.info.shopmanagement;

import java.util.List;
import java.util.Optional;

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
        return repo.findAll();
    }

    @Override
    public void deleteAdmin(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public MallAdmin getAdminById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public MallAdmin updateAdmin(Integer id, MallAdmin admin) {
        Optional<MallAdmin> existingAdminOpt = repo.findById(id);
        if (existingAdminOpt.isPresent()) {
            MallAdmin existingAdmin = existingAdminOpt.get();
            existingAdmin.setName(admin.getName());
            existingAdmin.setEmail(admin.getEmail());
            existingAdmin.setPhone(admin.getPhone());
            existingAdmin.setPassword(admin.getPassword());
            existingAdmin.setRole(admin.getRole());
            return repo.save(existingAdmin);
        } else {
            return null; 
        }
    }
}
