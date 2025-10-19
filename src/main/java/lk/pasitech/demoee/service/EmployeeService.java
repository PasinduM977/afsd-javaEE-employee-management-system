package lk.pasitech.demoee.service;

import lk.pasitech.demoee.dto.EmployeeDto;

import java.util.ArrayList;

public interface EmployeeService {
    boolean saveEmployee(EmployeeDto employeeDto);
    boolean updateEmployee(EmployeeDto employeeDto);
    boolean deleteEmployee(int idNo);
    ArrayList<EmployeeDto> getAllEmployee();
    EmployeeDto searchEmployee (int idNo);
}
