package com.NTD.k23cnt1.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "gio_hang")
public class GioHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 1 user chỉ có 1 giỏ
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @OneToMany(mappedBy = "gioHang", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GioHangItem> items;

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<GioHangItem> getItems() {
        return items;
    }

    public void setItems(List<GioHangItem> items) {
        this.items = items;
    }
}
