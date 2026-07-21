package za.ac.cput.waltons.factory;

import za.ac.cput.waltons.model.Payslip;

public class PayslipFactory {

    public static Payslip createPayslip(double amount, Long employeeId){

        Payslip myPayslip = new Payslip.Builder()
                .amount(amount)
                .employeeId(employeeId)
                .build();

        return myPayslip;

    }
}
