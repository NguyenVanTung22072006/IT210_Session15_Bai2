# Phần 1 - Phân tích logic

## 1. Nguyên nhân

* Trong Spring Data JPA, các query mặc định là **SELECT**
* Query dạng `UPDATE` hoặc `DELETE` phải khai báo rõ là **modifying query**

→ Đoạn code thiếu:

* `@Modifying` → để báo đây là query thay đổi dữ liệu
* `@Transactional` → để đảm bảo có transaction commit

---

## 2. Hệ quả

* Câu lệnh UPDATE không được thực thi xuống database
* Không có lỗi vì cú pháp vẫn hợp lệ
  → Hệ thống báo "thành công" nhưng dữ liệu không thay đổi

---

## 3. Kết luận

Thiếu `@Modifying` và `@Transactional`
→ Query không được thực thi → gây lỗi logic nghiêm trọng
