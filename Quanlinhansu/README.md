# Hệ Thống Quản Lý Nhân Sự

## Mô tả
Đây là một ứng dụng quản lý nhân sự đơn giản được viết bằng Java Swing. Ứng dụng cho phép quản lý thông tin nhân viên với các chức năng cơ bản như thêm, sửa, xóa và tìm kiếm.

## Tính năng chính
- ✅ **Thêm nhân viên mới**: Nhập đầy đủ thông tin nhân viên
- ✅ **Cập nhật thông tin**: Chỉnh sửa thông tin nhân viên đã có
- ✅ **Xóa nhân viên**: Xóa nhân viên khỏi hệ thống (có xác nhận)
- ✅ **Tìm kiếm**: Tìm kiếm theo tên hoặc phòng ban
- ✅ **Hiển thị danh sách**: Xem tất cả nhân viên trong bảng
- ✅ **Validation**: Kiểm tra tính hợp lệ của dữ liệu đầu vào

## Cấu trúc dự án
```
src/quanlinhansu/
├── Employee.java          # Class đại diện cho nhân viên
├── EmployeeManager.java   # Class quản lý danh sách nhân viên
├── EmployeePanel.java     # Giao diện chính (GUI)
└── Quanlinhansu.java     # Class main để chạy ứng dụng
```

## Cách chạy ứng dụng

### 1. Compile
```bash
javac -d build src/quanlinhansu/*.java
```

### 2. Chạy
```bash
java -cp build quanlinhansu.Quanlinhansu
```

## Hướng dẫn sử dụng

### Thêm nhân viên mới
1. Điền đầy đủ thông tin vào các ô input
2. Nhấn nút **"Thêm"**
3. Hệ thống sẽ kiểm tra và thông báo kết quả

### Cập nhật thông tin nhân viên
1. Click chọn nhân viên trong bảng
2. Thông tin sẽ tự động hiển thị trong form
3. Chỉnh sửa thông tin cần thiết
4. Nhấn nút **"Cập nhật"**

### Xóa nhân viên
1. Click chọn nhân viên trong bảng
2. Nhấn nút **"Xóa"**
3. Xác nhận trong hộp thoại

### Tìm kiếm nhân viên
1. Nhập từ khóa vào ô **"Tìm kiếm"**
2. Nhấn nút **"Tìm"** hoặc Enter
3. Kết quả sẽ hiển thị trong bảng

### Các chức năng khác
- **"Làm mới"**: Xóa nội dung form
- **"Tải lại"**: Hiển thị lại tất cả nhân viên

## Thông tin nhân viên
Mỗi nhân viên bao gồm các thông tin:
- **Mã nhân viên**: Mã định danh duy nhất (bắt buộc)
- **Tên**: Họ và tên nhân viên (bắt buộc)
- **Chức vụ**: Vị trí công việc
- **Phòng ban**: Phòng ban làm việc
- **Lương**: Mức lương (phải là số >= 0)
- **Số điện thoại**: Thông tin liên lạc
- **Email**: Địa chỉ email (phải chứa ký tự @)

## Validation Rules
- Mã nhân viên không được trống và phải duy nhất
- Tên nhân viên không được trống
- Lương phải là số và không được âm
- Email phải có định dạng hợp lệ (chứa @)

## Dữ liệu mẫu
Ứng dụng đã có sẵn 3 nhân viên mẫu để demo:
1. **NV001** - Nguyễn Văn An (IT)
2. **NV002** - Trần Thị Bình (Kế toán)
3. **NV003** - Lê Văn Cường (Nhân sự)

## Yêu cầu hệ thống
- Java 8 trở lên
- Hệ điều hành: Windows/Linux/macOS

## Tác giả
- **Ngôn ngữ**: Java
- **GUI Framework**: Swing
- **IDE**: NetBeans (tương thích)

## Ghi chú
- Dữ liệu chỉ lưu trong bộ nhớ, sẽ mất khi tắt ứng dụng
- Giao diện đơn giản, dễ sử dụng
- Code được chú thích chi tiết bằng tiếng Việt
