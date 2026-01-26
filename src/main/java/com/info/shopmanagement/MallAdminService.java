package com.info.shopmanagement;

import java.time.OffsetDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "adminmanagement")
public class MallAdminService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admin_id")
    private Integer adminId;
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @Column(name = "phone")
    private String phone;
    @Column(name = "password", nullable = false)
    private String password;
    @Column(name = "role")
    private String role;
    public MallAdminService() {
        super();
    }
    public MallAdminService(Integer adminId, String email, String phone, String password, String role) {
        super();
        this.adminId = adminId;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.role = role;
    }
   

    public Integer getAdminId() {
		return adminId;
	}
	public void setAdminId(Integer adminId) {
		this.adminId = adminId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
    public String toString() {
        return "MallAdminService [adminId=" + adminId + ", email=" + email + ", phone=" + phone 
               + ", password=" + password + ", role=" + role + "]";
    }
}