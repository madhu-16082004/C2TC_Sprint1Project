
package com.info.shopmanagement;

import java.util.List;

public interface MallAdminService {

    MallAdmin saveAdmin(MallAdmin admin);

    List<MallAdmin> getAllAdmins();

    MallAdmin getAdminById(Integer id);

    MallAdmin updateAdmin(Integer id, MallAdmin admin);

    void deleteAdmin(Integer id);
}
