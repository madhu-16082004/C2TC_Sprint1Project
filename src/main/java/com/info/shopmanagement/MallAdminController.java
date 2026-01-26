package com.info.shopmanagement;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mall")
public class MallAdminController {

    @Autowired
    private MallAdminRepository repo;

    @GetMapping("/admin")
    public List<MallAdminService> getAllAdmins() {
        return repo.findAll();
    }
}
