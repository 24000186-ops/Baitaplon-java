package quanlinhansu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Giao diện chính để quản lý nhân sự
 * Sử dụng Swing để tạo giao diện người dùng
 */
public class EmployeePanel extends JFrame {
    // Đối tượng quản lý nhân viên
    private EmployeeManager employeeManager;
    
    // Các thành phần giao diện
    private JTable employeeTable;           // Bảng hiển thị danh sách nhân viên
    private DefaultTableModel tableModel;   // Model cho bảng
    private JTextField txtId, txtName, txtPosition, txtDepartment, txtSalary, txtPhone, txtEmail;
    private JTextField txtSearch;           // Ô tìm kiếm
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnRefresh;
    
    /**
     * Constructor khởi tạo giao diện
     */
    public EmployeePanel() {
        employeeManager = new EmployeeManager();
        initializeGUI();
        loadEmployeeData();
    }
    
    /**
     * Khởi tạo giao diện người dùng
     */
    private void initializeGUI() {
        setTitle("Hệ Thống Quản Lý Nhân Sự");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Tạo panel chính
        createInputPanel();
        createTablePanel();
        createButtonPanel();
        
        // Thiết lập kích thước và hiển thị
        setSize(1000, 700);
        setLocationRelativeTo(null); // Căn giữa màn hình
        setVisible(true);
    }
    
    /**
     * Tạo panel nhập liệu
     */
    private void createInputPanel() {
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông Tin Nhân Viên"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Hàng 1: Mã NV và Tên
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Mã NV:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(15);
        inputPanel.add(txtId, gbc);
        
        gbc.gridx = 2;
        inputPanel.add(new JLabel("Tên:"), gbc);
        gbc.gridx = 3;
        txtName = new JTextField(15);
        inputPanel.add(txtName, gbc);
        
        // Hàng 2: Chức vụ và Phòng ban
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Chức vụ:"), gbc);
        gbc.gridx = 1;
        txtPosition = new JTextField(15);
        inputPanel.add(txtPosition, gbc);
        
        gbc.gridx = 2;
        inputPanel.add(new JLabel("Phòng ban:"), gbc);
        gbc.gridx = 3;
        txtDepartment = new JTextField(15);
        inputPanel.add(txtDepartment, gbc);
        
        // Hàng 3: Lương và SĐT
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Lương:"), gbc);
        gbc.gridx = 1;
        txtSalary = new JTextField(15);
        inputPanel.add(txtSalary, gbc);
        
        gbc.gridx = 2;
        inputPanel.add(new JLabel("SĐT:"), gbc);
        gbc.gridx = 3;
        txtPhone = new JTextField(15);
        inputPanel.add(txtPhone, gbc);
        
        // Hàng 4: Email
        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtEmail = new JTextField(15);
        inputPanel.add(txtEmail, gbc);
        
        add(inputPanel, BorderLayout.NORTH);
    }
    
    /**
     * Tạo panel chứa bảng dữ liệu
     */
    private void createTablePanel() {
        // Tạo model cho bảng
        String[] columnNames = {"Mã NV", "Tên", "Chức vụ", "Phòng ban", "Lương", "SĐT", "Email"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho phép chỉnh sửa trực tiếp trên bảng
            }
        };
        
        // Tạo bảng
        employeeTable = new JTable(tableModel);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Thêm sự kiện khi click vào hàng trong bảng
        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedEmployeeToForm();
            }
        });
        
        // Đặt bảng vào scroll pane
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh Sách Nhân Viên"));
        
        add(scrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Tạo panel chứa các nút chức năng
     */
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        // Tạo các nút
        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Cập nhật");
        btnDelete = new JButton("Xóa");
        btnClear = new JButton("Làm mới");
        btnRefresh = new JButton("Tải lại");
        
        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.add(new JLabel("Tìm kiếm:"));
        txtSearch = new JTextField(20);
        btnSearch = new JButton("Tìm");
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        
        // Thêm các nút vào panel
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(Box.createHorizontalStrut(20)); // Khoảng cách
        buttonPanel.add(searchPanel);
        
        // Thêm sự kiện cho các nút
        addButtonListeners();
        
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Thêm sự kiện cho các nút
     */
    private void addButtonListeners() {
        // Nút thêm nhân viên
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addEmployee();
            }
        });

        // Nút cập nhật nhân viên
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateEmployee();
            }
        });

        // Nút xóa nhân viên
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteEmployee();
            }
        });

        // Nút làm mới form
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        // Nút tải lại dữ liệu
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadEmployeeData();
            }
        });

        // Nút tìm kiếm
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchEmployee();
            }
        });

        // Cho phép tìm kiếm khi nhấn Enter trong ô tìm kiếm
        txtSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchEmployee();
            }
        });
    }

    /**
     * Thêm nhân viên mới
     */
    private void addEmployee() {
        try {
            // Lấy dữ liệu từ form
            Employee employee = getEmployeeFromForm();

            // Kiểm tra dữ liệu hợp lệ
            if (!validateEmployeeData(employee)) {
                return;
            }

            // Thêm nhân viên
            if (employeeManager.addEmployee(employee)) {
                JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                loadEmployeeData();
            } else {
                JOptionPane.showMessageDialog(this, "Mã nhân viên đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi thêm nhân viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Cập nhật thông tin nhân viên
     */
    private void updateEmployee() {
        try {
            // Kiểm tra xem có nhân viên nào được chọn không
            int selectedRow = employeeTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần cập nhật!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Lấy dữ liệu từ form
            Employee employee = getEmployeeFromForm();

            // Kiểm tra dữ liệu hợp lệ
            if (!validateEmployeeData(employee)) {
                return;
            }

            // Cập nhật nhân viên
            if (employeeManager.updateEmployee(employee)) {
                JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadEmployeeData();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên để cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật nhân viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Xóa nhân viên
     */
    private void deleteEmployee() {
        try {
            // Kiểm tra xem có nhân viên nào được chọn không
            int selectedRow = employeeTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Xác nhận xóa
            String employeeId = (String) tableModel.getValueAt(selectedRow, 0);
            String employeeName = (String) tableModel.getValueAt(selectedRow, 1);

            int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa nhân viên " + employeeName + " (Mã: " + employeeId + ")?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (employeeManager.deleteEmployee(employeeId)) {
                    JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                    loadEmployeeData();
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể xóa nhân viên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi xóa nhân viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Tìm kiếm nhân viên
     */
    private void searchEmployee() {
        String searchText = txtSearch.getText().trim();
        if (searchText.isEmpty()) {
            loadEmployeeData(); // Hiển thị tất cả nếu không có từ khóa
            return;
        }

        // Tìm kiếm theo tên
        List<Employee> searchResults = employeeManager.searchEmployeesByName(searchText);

        // Nếu không tìm thấy theo tên, thử tìm theo phòng ban
        if (searchResults.isEmpty()) {
            searchResults = employeeManager.searchEmployeesByDepartment(searchText);
        }

        // Hiển thị kết quả tìm kiếm
        displayEmployees(searchResults);

        if (searchResults.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên nào!", "Kết quả tìm kiếm", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Lấy thông tin nhân viên từ form
     * @return Đối tượng Employee với thông tin từ form
     */
    private Employee getEmployeeFromForm() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String position = txtPosition.getText().trim();
        String department = txtDepartment.getText().trim();
        String salaryText = txtSalary.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();

        // Chuyển đổi lương từ chuỗi sang số
        double salary = 0.0;
        try {
            salary = Double.parseDouble(salaryText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Lương phải là số hợp lệ!");
        }

        return new Employee(id, name, position, department, salary, phone, email);
    }

    /**
     * Kiểm tra tính hợp lệ của dữ liệu nhân viên
     * @param employee Nhân viên cần kiểm tra
     * @return true nếu dữ liệu hợp lệ, false nếu không hợp lệ
     */
    private boolean validateEmployeeData(Employee employee) {
        // Kiểm tra mã nhân viên
        if (employee.getId().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã nhân viên không được để trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtId.requestFocus();
            return false;
        }

        // Kiểm tra tên
        if (employee.getName().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên nhân viên không được để trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtName.requestFocus();
            return false;
        }

        // Kiểm tra lương
        if (employee.getSalary() < 0) {
            JOptionPane.showMessageDialog(this, "Lương không được âm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtSalary.requestFocus();
            return false;
        }

        // Kiểm tra email (đơn giản)
        if (!employee.getEmail().isEmpty() && !employee.getEmail().contains("@")) {
            JOptionPane.showMessageDialog(this, "Email không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return false;
        }

        return true;
    }

    /**
     * Xóa nội dung form
     */
    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtPosition.setText("");
        txtDepartment.setText("");
        txtSalary.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtId.requestFocus(); // Đưa con trỏ về ô mã nhân viên
    }

    /**
     * Tải dữ liệu nhân viên vào bảng
     */
    private void loadEmployeeData() {
        List<Employee> employees = employeeManager.getAllEmployees();
        displayEmployees(employees);
    }

    /**
     * Hiển thị danh sách nhân viên lên bảng
     * @param employees Danh sách nhân viên cần hiển thị
     */
    private void displayEmployees(List<Employee> employees) {
        // Xóa dữ liệu cũ
        tableModel.setRowCount(0);

        // Thêm dữ liệu mới
        for (Employee employee : employees) {
            Object[] rowData = {
                employee.getId(),
                employee.getName(),
                employee.getPosition(),
                employee.getDepartment(),
                String.format("%.0f", employee.getSalary()), // Định dạng lương
                employee.getPhone(),
                employee.getEmail()
            };
            tableModel.addRow(rowData);
        }
    }

    /**
     * Tải thông tin nhân viên được chọn lên form
     */
    private void loadSelectedEmployeeToForm() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow != -1) {
            // Lấy dữ liệu từ bảng
            String id = (String) tableModel.getValueAt(selectedRow, 0);
            String name = (String) tableModel.getValueAt(selectedRow, 1);
            String position = (String) tableModel.getValueAt(selectedRow, 2);
            String department = (String) tableModel.getValueAt(selectedRow, 3);
            String salary = (String) tableModel.getValueAt(selectedRow, 4);
            String phone = (String) tableModel.getValueAt(selectedRow, 5);
            String email = (String) tableModel.getValueAt(selectedRow, 6);

            // Đưa dữ liệu lên form
            txtId.setText(id);
            txtName.setText(name);
            txtPosition.setText(position);
            txtDepartment.setText(department);
            txtSalary.setText(salary);
            txtPhone.setText(phone);
            txtEmail.setText(email);
        }
    }
}
