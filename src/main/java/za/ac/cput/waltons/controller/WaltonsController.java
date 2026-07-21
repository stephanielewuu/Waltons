package za.ac.cput.waltons.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import za.ac.cput.waltons.model.Employee;
import za.ac.cput.waltons.service.EmployeeService;

import java.util.List;

@RestController ("/waltons")

public class WaltonsController {
        private EmployeeService employeeService;

        @Autowired
        public WaltonsController(EmployeeService employeeService) {
                this.employeeService = employeeService;
        }


        @GetMapping("/getEmployees")
        public List<Employee> getAllEmployees(){
                        return employeeService.getAll();
        }

        @PostMapping("/addEmployee")
        public Employee addEmployee(@RequestBody Employee employee){
                return employeeService.create(employee);
        }
}
