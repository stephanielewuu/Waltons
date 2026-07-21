package za.ac.cput.waltons.factory;

import za.ac.cput.waltons.model.Employee;

public class EmployeeFactory {

    public static Employee createEmployee(String phoneNumber, double salary) {

        if(phoneNumber.length() != 10){
            return null;
        }

        if(salary < 30 * 8 * 22){
            return null;
        }

        Employee myEmployee = new Employee.Builder()
                .phoneNumber(phoneNumber)
                .salary(salary)
                .build();

        return myEmployee;
}
}
