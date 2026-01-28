package com.info.shopmanagement;

import java.util.List;

public interface MallAdminService {

    MallAdmin saveAdmin(MallAdmin admin);

    List<MallAdmin> getAllAdmins();

    void deleteAdmin(Integer id);

    MallAdmin getAdminById(Integer id);
}