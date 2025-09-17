package quanlinhansu;

import javax.swing.SwingUtilities;

/**
 * Class chính để khởi chạy ứng dụng quản lý nhân sự
 * @author Admin
 */
public class Quanlinhansu {

    /**
     * Phương thức main - điểm bắt đầu của chương trình
     * @param args tham số dòng lệnh
     */
    public static void main(String[] args) {
        // Chạy giao diện trên Event Dispatch Thread để đảm bảo thread-safe
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Tạo và hiển thị cửa sổ chính
                new EmployeePanel();
                System.out.println("Hệ thống quản lý nhân sự đã được khởi động!");
            }
        });
    }
}
