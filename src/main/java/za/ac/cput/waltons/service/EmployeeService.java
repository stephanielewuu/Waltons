package za.ac.cput.waltons.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.waltons.model.Employee;
import za.ac.cput.waltons.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService implements IEmployee{

   private EmployeeRepository employeeRepository;

   @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee create(Employee entity) {
        return employeeRepository.save(entity);
    }

    @Override
    public Optional<Employee> getByID(Long aLong) {
        return employeeRepository.findById(aLong);
    }

    @Override
    public List<Employee> getAll() {
       return employeeRepository.findAll();
    }

    @Override
    public Employee update(Long aLong, Employee entity) {
       if (employeeRepository.existsById(aLong)){
           return employeeRepository.save(entity);
       }
       return null;
    }

    @Override
    public void delete(Long aLong) {
        employeeRepository.deleteById(aLong);
    }
}
