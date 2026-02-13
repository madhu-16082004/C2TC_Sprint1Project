package com.info.shopmanagement;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MallAdminRepository extends JpaRepository<MallAdmin, Integer> {

    List<MallAdmin> findAllByOrderByAdminIdAsc();
}
