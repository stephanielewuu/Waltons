package za.ac.cput.waltons.factory;

import org.junit.jupiter.api.Test;
import za.ac.cput.waltons.model.Employee;

import static org.junit.jupiter.api.Assertions.*;

class AddressFactoryTest {

    @Test
    public void myTest(){
        int a = 2;
        int b = 3;

        int result = a + b;

        assertEquals(5, result);
    }
    @Test
    public void testThatSalaryIsLow(){
        Employee davis = EmployeeFactory.createEmployee("1234567891", 5000);
        assertNull(davis);
    }

    @Test
    public void testThatPhoneNumberIsWrong(){
        Employee davis = EmployeeFactory.createEmployee("123456791", 6000);
        assertNull(davis);
    }


}