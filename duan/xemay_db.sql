DROP DATABASE IF EXISTS xemay_db;
CREATE DATABASE xemay_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE xemay_db;

-- ================= USERS =================
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
) ENGINE=InnoDB;

-- ================= LOAI XE =================
CREATE TABLE loai_xe (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten_loai VARCHAR(100) NOT NULL UNIQUE,
    hinh_anh VARCHAR(255)
) ENGINE=InnoDB;

-- ================= XE MAY =================
CREATE TABLE xe_may (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten_xe VARCHAR(255) NOT NULL,
    nam_san_xuat INT NOT NULL,
    phan_khoi INT,
    gia DECIMAL(15,0) NOT NULL,
    mo_ta TEXT,
    hinh_anh VARCHAR(255),
    loai_id BIGINT NOT NULL,
    CONSTRAINT fk_xe_loai
        FOREIGN KEY (loai_id)
        REFERENCES loai_xe(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE INDEX idx_xe_ten  ON xe_may(ten_xe);
CREATE INDEX idx_xe_gia  ON xe_may(gia);
CREATE INDEX idx_xe_loai ON xe_may(loai_id);

-- ================= HINH ANH =================
CREATE TABLE hinh_anh (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    url VARCHAR(255) NOT NULL,
    xe_id BIGINT NOT NULL,
    CONSTRAINT fk_hinh_anh_xe
        FOREIGN KEY (xe_id)
        REFERENCES xe_may(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- ================= GIO HANG =================
CREATE TABLE gio_hang (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    CONSTRAINT fk_gio_hang_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- ================= GIO HANG ITEM =================
-- 🔥 BỔ SUNG ĐÚNG CÁC CỘT ENTITY ĐANG DÙNG
CREATE TABLE gio_hang_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    gio_hang_id BIGINT NOT NULL,
    xe_id BIGINT NOT NULL,
    so_luong INT NOT NULL,
    gia_tai_thoi_diem_dat DECIMAL(15,0) NOT NULL,
    ngay_dat DATETIME,
    CONSTRAINT fk_item_gio_hang
        FOREIGN KEY (gio_hang_id)
        REFERENCES gio_hang(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_item_xe
        FOREIGN KEY (xe_id)
        REFERENCES xe_may(id)
        ON DELETE CASCADE,
    CONSTRAINT uk_cart_xe UNIQUE (gio_hang_id, xe_id)
) ENGINE=InnoDB;

-- ================= DON HANG =================
CREATE TABLE don_hang (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    ngay_tao DATETIME NOT NULL,
    trang_thai VARCHAR(50) NOT NULL,
    CONSTRAINT fk_donhang_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- ================= DON HANG ITEM =================
CREATE TABLE don_hang_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    don_hang_id BIGINT NOT NULL,
    xe_id BIGINT NOT NULL,
    gia_mua DECIMAL(15,0) NOT NULL,
    so_luong INT NOT NULL,
    CONSTRAINT fk_donhangitem_donhang
        FOREIGN KEY (don_hang_id)
        REFERENCES don_hang(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_donhangitem_xe
        FOREIGN KEY (xe_id)
        REFERENCES xe_may(id)
) ENGINE=InnoDB;

-- ================= DATA LOAI XE =================
INSERT INTO loai_xe (id, ten_loai, hinh_anh) VALUES
(1, 'Phân khối lớn', 'xecon3.jpg'),
(2, 'Tay ga', 'xetayga10.jpg'),
(3, 'Xe số', 'xeso13.jpg'),
(4, 'Xe côn tay', 'xemoto16.jpg');

-- ================= DATA XE MAY =================
INSERT INTO xe_may
(id, ten_xe, nam_san_xuat, phan_khoi, gia, mo_ta, hinh_anh, loai_id)
VALUES
(1,'Yamaha MT-09',2023,890,345000000,'Naked bike mạnh mẽ','xecon1.jpg',1),
(2,'Yamaha MT-07',2022,689,285000000,'Thiết kế thể thao','xecon2.jpg',1),
(3,'Yamaha R7',2023,689,300000000,'Sport bike cao cấp','xecon3.jpg',1),
(4,'Yamaha R1',2022,998,700000000,'Superbike','xecon4.jpg',1),
(5,'Yamaha Tracer 9',2023,890,420000000,'Touring bike','xecon5.jpg',1),

(6,'Yamaha Grande',2023,125,46000000,'Tay ga nữ','xetayga6.jpg',2),
(7,'Yamaha Janus',2022,125,33000000,'Tiết kiệm xăng','xetayga7.jpg',2),
(8,'Yamaha Latte',2022,125,38000000,'Thiết kế sang','xetayga8.jpg',2),
(9,'Yamaha FreeGo',2023,125,39000000,'Tay ga thể thao','xetayga9.jpg',2),
(10,'Yamaha NVX 155',2023,155,56000000,'Tay ga thể thao','xetayga10.jpg',2),

(11,'Yamaha Sirius',2022,110,21000000,'Xe số phổ thông','xeso11.jpg',3),
(12,'Yamaha Jupiter',2022,115,30000000,'Xe số cao cấp','xeso12.jpg',3),
(13,'Yamaha Taurus',2021,110,19000000,'Bền bỉ','xeso13.jpg',3),
(14,'Yamaha Spark',2023,115,25000000,'Phong cách trẻ','xeso14.jpg',3),
(15,'Yamaha Finn',2023,115,27000000,'Thiết kế mới','xeso15.jpg',3),

(16,'Yamaha Exciter 155',2023,155,48000000,'Côn tay thể thao','xemoto16.jpg',4),
(17,'Yamaha Exciter 150',2022,150,45000000,'Côn tay phổ biến','xemoto17.jpg',4),
(18,'Yamaha MT-15',2023,155,69000000,'Naked bike','xemoto18.jpg',4),
(19,'Yamaha R15 V4',2023,155,78000000,'Sport bike nhỏ','xemoto19.jpg',4),
(20,'Yamaha XSR 155',2023,155,77000000,'Retro hiện đại','xemoto20.jpg',4);
