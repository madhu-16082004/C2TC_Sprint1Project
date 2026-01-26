package com.info.shopmanagement;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MallAdminRepository 
        extends JpaRepository<MallAdminService, Integer> {
}
