package quanlinhansu;

import java.util.ArrayList;
import java.util.List;

/**
 * Class quản lý danh sách nhân viên
 * Cung cấp các chức năng thêm, sửa, xóa, tìm kiếm nhân viên
 */
public class EmployeeManager {
    // Danh sách chứa tất cả nhân viên
    private List<Employee> employees;
    
    /**
     * Constructor khởi tạo danh sách nhân viên rỗng
     */
    public EmployeeManager() {
        this.employees = new ArrayList<>();
        // Thêm một số nhân viên mẫu để demo
        initSampleData();
    }
    
    /**
     * Khởi tạo dữ liệu mẫu
     */
    private void initSampleData() {
        addEmployee(new Employee("NV001", "Nguyễn Văn An", "Nhân viên", "IT", 15000000, "0901234567", "an@company.com"));
        addEmployee(new Employee("NV002", "Trần Thị Bình", "Trưởng phòng", "Kế toán", 25000000, "0902345678", "binh@company.com"));
        addEmployee(new Employee("NV003", "Lê Văn Cường", "Nhân viên", "Nhân sự", 12000000, "0903456789", "cuong@company.com"));
    }
    
    /**
     * Thêm nhân viên mới vào danh sách
     * @param employee Nhân viên cần thêm
     * @return true nếu thêm thành công, false nếu mã nhân viên đã tồn tại
     */
    public boolean addEmployee(Employee employee) {
        // Kiểm tra xem mã nhân viên đã tồn tại chưa
        if (findEmployeeById(employee.getId()) != null) {
            return false; // Mã nhân viên đã tồn tại
        }
        employees.add(employee);
        return true;
    }
    
    /**
     * Cập nhật thông tin nhân viên
     * @param updatedEmployee Nhân viên với thông tin mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy nhân viên
     */
    public boolean updateEmployee(Employee updatedEmployee) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId().equals(updatedEmployee.getId())) {
                employees.set(i, updatedEmployee);
                return true;
            }
        }
        return false; // Không tìm thấy nhân viên
    }
    
    /**
     * Xóa nhân viên khỏi danh sách
     * @param employeeId Mã nhân viên cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    public boolean deleteEmployee(String employeeId) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId().equals(employeeId)) {
                employees.remove(i);
                return true;
            }
        }
        return false; // Không tìm thấy nhân viên
    }
    
    /**
     * Tìm nhân viên theo mã
     * @param employeeId Mã nhân viên cần tìm
     * @return Nhân viên nếu tìm thấy, null nếu không tìm thấy
     */
    public Employee findEmployeeById(String employeeId) {
        for (Employee employee : employees) {
            if (employee.getId().equals(employeeId)) {
                return employee;
            }
        }
        return null; // Không tìm thấy
    }
    
    /**
     * Tìm kiếm nhân viên theo tên (tìm kiếm gần đúng)
     * @param name Tên cần tìm
     * @return Danh sách nhân viên có tên chứa từ khóa tìm kiếm
     */
    public List<Employee> searchEmployeesByName(String name) {
        List<Employee> result = new ArrayList<>();
        String searchName = name.toLowerCase().trim();
        
        for (Employee employee : employees) {
            if (employee.getName().toLowerCase().contains(searchName)) {
                result.add(employee);
            }
        }
        return result;
    }
    
    /**
     * Tìm kiếm nhân viên theo phòng ban
     * @param department Phòng ban cần tìm
     * @return Danh sách nhân viên thuộc phòng ban đó
     */
    public List<Employee> searchEmployeesByDepartment(String department) {
        List<Employee> result = new ArrayList<>();
        String searchDept = department.toLowerCase().trim();
        
        for (Employee employee : employees) {
            if (employee.getDepartment().toLowerCase().contains(searchDept)) {
                result.add(employee);
            }
        }
        return result;
    }
    
    /**
     * Lấy tất cả nhân viên
     * @return Danh sách tất cả nhân viên
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees); // Trả về bản sao để bảo vệ dữ liệu gốc
    }
    
    /**
     * Lấy số lượng nhân viên
     * @return Số lượng nhân viên hiện tại
     */
    public int getEmployeeCount() {
        return employees.size();
    }
    
    /**
     * Kiểm tra xem danh sách có rỗng không
     * @return true nếu danh sách rỗng, false nếu có nhân viên
     */
    public boolean isEmpty() {
        return employees.isEmpty();
    }
    
    /**
     * Xóa tất cả nhân viên (dùng để reset dữ liệu)
     */
    public void clearAllEmployees() {
        employees.clear();
    }
}
