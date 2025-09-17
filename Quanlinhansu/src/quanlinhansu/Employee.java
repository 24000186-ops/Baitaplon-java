package quanlinhansu;

/**
 * Class đại diện cho một nhân viên trong hệ thống
 * Chứa các thông tin cơ bản của nhân viên
 */
public class Employee {
    // Các thuộc tính của nhân viên
    private String id;          // Mã nhân viên
    private String name;        // Tên nhân viên
    private String position;    // Chức vụ
    private String department;  // Phòng ban
    private double salary;      // Lương
    private String phone;       // Số điện thoại
    private String email;       // Email
    
    /**
     * Constructor mặc định
     */
    public Employee() {
        this.id = "";
        this.name = "";
        this.position = "";
        this.department = "";
        this.salary = 0.0;
        this.phone = "";
        this.email = "";
    }
    
    /**
     * Constructor với đầy đủ thông tin
     * @param id Mã nhân viên
     * @param name Tên nhân viên
     * @param position Chức vụ
     * @param department Phòng ban
     * @param salary Lương
     * @param phone Số điện thoại
     * @param email Email
     */
    public Employee(String id, String name, String position, String department, 
                   double salary, String phone, String email) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.department = department;
        this.salary = salary;
        this.phone = phone;
        this.email = email;
    }
    
    // Các phương thức getter và setter
    
    /**
     * Lấy mã nhân viên
     * @return Mã nhân viên
     */
    public String getId() {
        return id;
    }
    
    /**
     * Thiết lập mã nhân viên
     * @param id Mã nhân viên mới
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Lấy tên nhân viên
     * @return Tên nhân viên
     */
    public String getName() {
        return name;
    }
    
    /**
     * Thiết lập tên nhân viên
     * @param name Tên nhân viên mới
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Lấy chức vụ
     * @return Chức vụ
     */
    public String getPosition() {
        return position;
    }
    
    /**
     * Thiết lập chức vụ
     * @param position Chức vụ mới
     */
    public void setPosition(String position) {
        this.position = position;
    }
    
    /**
     * Lấy phòng ban
     * @return Phòng ban
     */
    public String getDepartment() {
        return department;
    }
    
    /**
     * Thiết lập phòng ban
     * @param department Phòng ban mới
     */
    public void setDepartment(String department) {
        this.department = department;
    }
    
    /**
     * Lấy lương
     * @return Lương
     */
    public double getSalary() {
        return salary;
    }
    
    /**
     * Thiết lập lương
     * @param salary Lương mới
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    /**
     * Lấy số điện thoại
     * @return Số điện thoại
     */
    public String getPhone() {
        return phone;
    }
    
    /**
     * Thiết lập số điện thoại
     * @param phone Số điện thoại mới
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    /**
     * Lấy email
     * @return Email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Thiết lập email
     * @param email Email mới
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Chuyển đổi thông tin nhân viên thành chuỗi
     * @return Chuỗi chứa thông tin nhân viên
     */
    @Override
    public String toString() {
        return "Nhân viên{" +
                "Mã='" + id + '\'' +
                ", Tên='" + name + '\'' +
                ", Chức vụ='" + position + '\'' +
                ", Phòng ban='" + department + '\'' +
                ", Lương=" + salary +
                ", SĐT='" + phone + '\'' +
                ", Email='" + email + '\'' +
                '}';
    }
}
