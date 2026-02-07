package com.info.shopmanagement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mall")
public class MallAdminController {

    @Autowired
    private MallAdminService service;
    
    @PostMapping("/admin")
    public MallAdmin addAdmin(@RequestBody MallAdmin admin) {
        return service.saveAdmin(admin);
    }

    @GetMapping("/admin")
    public List<MallAdmin> getAllAdmins() {
        return service.getAllAdmins();
    }
    @GetMapping("/admin/{id}")
    public MallAdmin getAdminById(@PathVariable Integer id) {
        return service.getAdminById(id);
    }

    @PutMapping("/admin/{id}")
    public MallAdmin updateAdmin(
            @PathVariable Integer id,
            @RequestBody MallAdmin admin) {
        return service.updateAdmin(id, admin);
    }
    
    @DeleteMapping("/admin/{id}")
    public String deleteAdmin(@PathVariable Integer id) {
        service.deleteAdmin(id);
        return "Admin deleted successfully";
    }
}
