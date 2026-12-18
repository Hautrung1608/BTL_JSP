-- ============================================
--  CSDL Quản lý sách - 3 bảng: the_loai, tac_gia, sach
-- ============================================
DROP DATABASE IF EXISTS quanlysach;
CREATE DATABASE quanlysach CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE quanlysach;

CREATE TABLE the_loai (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    ten     VARCHAR(100) NOT NULL,
    mo_ta   VARCHAR(255)
);

CREATE TABLE tac_gia (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    ten        VARCHAR(100) NOT NULL,
    quoc_tich  VARCHAR(50),
    nam_sinh   INT
);

CREATE TABLE sach (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    tieu_de      VARCHAR(200) NOT NULL,
    gia          DECIMAL(12,0) NOT NULL DEFAULT 0,
    so_luong     INT NOT NULL DEFAULT 0,
    nam_xuat_ban INT,
    tac_gia_id   INT,
    the_loai_id  INT,
    CONSTRAINT fk_sach_tacgia  FOREIGN KEY (tac_gia_id)  REFERENCES tac_gia(id),
    CONSTRAINT fk_sach_theloai FOREIGN KEY (the_loai_id) REFERENCES the_loai(id)
);

INSERT INTO the_loai (ten, mo_ta) VALUES
('Văn học', 'Tiểu thuyết, truyện ngắn'),
('Khoa học', 'Sách khoa học phổ thông'),
('Công nghệ thông tin', 'Lập trình, CSDL, mạng'),
('Kinh tế', 'Kinh doanh, tài chính');

INSERT INTO tac_gia (ten, quoc_tich, nam_sinh) VALUES
('Nguyễn Nhật Ánh', 'Việt Nam', 1955),
('Tô Hoài', 'Việt Nam', 1920),
('Stephen Hawking', 'Anh', 1942),
('Robert C. Martin', 'Mỹ', 1952),
('Yuval Noah Harari', 'Israel', 1976);

INSERT INTO sach (tieu_de, gia, so_luong, nam_xuat_ban, tac_gia_id, the_loai_id) VALUES
('Mắt biếc', 95000, 20, 1990, 1, 1),
('Cho tôi xin một vé đi tuổi thơ', 80000, 15, 2008, 1, 1),
('Dế Mèn phiêu lưu ký', 60000, 30, 1941, 2, 1),
('Lược sử thời gian', 120000, 10, 1988, 3, 2),
('Clean Code', 350000, 8, 2008, 4, 3),
('Clean Architecture', 320000, 5, 2017, 4, 3),
('Sapiens: Lược sử loài người', 210000, 12, 2011, 5, 4);
