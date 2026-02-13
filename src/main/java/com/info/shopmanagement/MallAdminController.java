package com.info.shopmanagement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/mall/admin")
public class MallAdminController {

    @Autowired
    private MallAdminService service;

    @GetMapping
    public List<MallAdmin> getAllAdmins() {
        return service.getAllAdmins();
    }

    @GetMapping("/{id}")
    public MallAdmin getAdminById(@PathVariable Integer id) {
        return service.getAdminById(id);
    }

    @PostMapping
    public MallAdmin addAdmin(@RequestBody MallAdmin admin) {
        return service.saveAdmin(admin);
    }

    @PutMapping("/{id}")
    public MallAdmin updateAdmin(
            @PathVariable Integer id,
            @RequestBody MallAdmin admin) {
        return service.updateAdmin(id, admin);
    }

    @DeleteMapping("/{id}")
    public void deleteAdmin(@PathVariable Integer id) {
        service.deleteAdmin(id);
    }
}
