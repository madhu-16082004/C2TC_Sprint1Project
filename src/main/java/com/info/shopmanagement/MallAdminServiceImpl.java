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
}
