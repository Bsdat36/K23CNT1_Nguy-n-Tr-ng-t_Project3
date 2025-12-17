package com.NTD.k23cnt1.service;

import com.NTD.k23cnt1.model.GioHang;
import com.NTD.k23cnt1.model.User;
import com.NTD.k23cnt1.repository.GioHangRepository;
import com.NTD.k23cnt1.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final GioHangRepository gioHangRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepo,
                       GioHangRepository gioHangRepo,
                       PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.gioHangRepo = gioHangRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // ===== TẠO ADMIN =====
    @PostConstruct
    public void initAdmin() {

        if (userRepo.findByUsername("nguyendat").isPresent()) return;

        User admin = new User();
        admin.setUsername("nguyendat");
        admin.setPassword(passwordEncoder.encode("123456"));
        admin.setRole("ADMIN");

        GioHang gh = new GioHang();
        gh.setUser(admin);
        admin.setGioHang(gh);

        userRepo.save(admin);
    }

    // ===== LẤY USER ĐANG ĐĂNG NHẬP =====
    public User getCurrentUser() {

        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (auth == null ||
                !auth.isAuthenticated() ||
                auth.getPrincipal().equals("anonymousUser")) {
            return null;
        }

        return userRepo
                .findByUsername(auth.getName())
                .orElse(null);
    }

    // ============================
    // ✅ METHOD BẠN ĐANG THIẾU
    // ============================
    public User findByUsername(String username) {
        return userRepo.findByUsername(username).orElse(null);
    }
}
