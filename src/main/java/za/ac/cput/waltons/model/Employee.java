package za.ac.cput.waltons.model;

import jakarta.persistence.*;

@Entity
public class Employee {



    // 1. Naming Variables/Members/Attributes

    private String name;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;
    @Column(unique = true)
    private String phoneNumber;
    private double salary;


    // 2. Private constructor so Employee can be created via the Builder.

    private Employee(Builder builder){
        this.name = builder.name;
        this.employeeId = builder.employeeId;
        this.phoneNumber = builder.phoneNumber;
        this.salary = builder.salary;
    }

    public Employee() {

    }

    // 3. Getters


    public String getName() {
        return name;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getSalary() {
        return salary;
    }

    //4. Builder (name,employee,address,phoneNumber,salary)

    public static class Builder{

        private String name;
        private Long employeeId;
        private String address;
        private String phoneNumber;
        private double salary;

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder employeeId(Long employeeId){
            this.employeeId = employeeId;
            return this;
        }

        public Builder address(String address){
            this.address = address;
            return this;
        }

        public Builder phoneNumber(String phoneNumber){
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder salary(double salary){
            this.salary = salary;
            return this;
        }

        // 5. Build Method

        public Employee build(){return new Employee(this);}
    }
}
