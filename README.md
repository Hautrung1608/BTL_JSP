# Ứng dụng JSP Quản lý sách

Ứng dụng web JSP/Servlet (mô hình MVC) thực hiện CRUD trên 3 bảng **Sách**, **Tác giả**, **Thể loại**;
hiển thị toàn bộ sách và tìm kiếm sách theo **tiêu đề** và **khoảng giá**.

## Công nghệ
- Java 17, Jakarta Servlet 6 / JSP / JSTL 3
- Apache Tomcat 10.1+ (hoặc 11)
- MySQL 8, JDBC
- Maven

## Cấu trúc
```
database.sql                     Script tạo CSDL + dữ liệu mẫu
src/main/resources/db.properties Cấu hình kết nối MySQL
src/main/java/com/bookstore/
  model/       Book, Author, Category
  dao/         BookDAO (có hàm search), AuthorDAO, CategoryDAO
  controller/  BookServlet (/sach), AuthorServlet (/tac-gia), CategoryServlet (/the-loai)
  util/        DBConnection, EncodingFilter (UTF-8), FormUtil
src/main/webapp/
  WEB-INF/views/  book-list.jsp, book-form.jsp, author-*.jsp, category-*.jsp, common/
  css/style.css
```

## Cơ sở dữ liệu
| Bảng      | Cột                                                                 |
|-----------|---------------------------------------------------------------------|
| the_loai  | id, ten, mo_ta                                                      |
| tac_gia   | id, ten, quoc_tich, nam_sinh                                        |
| sach      | id, tieu_de, gia, so_luong, nam_xuat_ban, tac_gia_id (FK), the_loai_id (FK) |

## Cách chạy
1. Tạo CSDL: chạy `database.sql` trong MySQL Workbench hoặc
   `mysql -u root -p < database.sql`
2. Sửa user/mật khẩu MySQL trong `src/main/resources/db.properties`.
3. Build: `mvn clean package` → tạo `target/QuanLySach.war`.
4. Copy file WAR vào thư mục `webapps/` của Tomcat 10.1+, khởi động Tomcat.
5. Mở http://localhost:8080/QuanLySach/

(Hoặc mở project bằng IntelliJ / Eclipse / NetBeans dạng Maven project và chạy trên Tomcat 10.1+.)

## Chức năng
- **Sách** (`/sach`): xem toàn bộ, thêm, sửa, xóa; tìm theo tiêu đề (chứa chuỗi),
  giá từ / giá đến (có thể kết hợp hoặc dùng riêng từng điều kiện).
- **Tác giả** (`/tac-gia`), **Thể loại** (`/the-loai`): thêm, sửa, xóa, xem danh sách.
  Không cho xóa tác giả / thể loại đang có sách (báo lỗi thân thiện).

> Lưu ý: dùng Tomcat 10.1 trở lên (package `jakarta.*`). Nếu bắt buộc dùng Tomcat 9,
> đổi `jakarta.servlet` → `javax.servlet` trong code và dùng JSTL 1.2.
