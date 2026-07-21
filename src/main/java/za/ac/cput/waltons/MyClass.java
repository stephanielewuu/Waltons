package za.ac.cput.waltons;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import za.ac.cput.waltons.model.Customer;
import za.ac.cput.waltons.repository.AddressRepository;
import za.ac.cput.waltons.repository.CustomerRepository;

@RestController
public class MyClass {

    private CustomerRepository customerRepository;
private AddressRepository addressRepository;

    @Autowired
    public MyClass(CustomerRepository customerRepository, AddressRepository addressRepository){
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
    }


    @GetMapping("/someCustomer")
    public String someCustomer(){

        Customer someCustomer = new Customer.Builder()
                .phoneNumber(0643261263)
                .build();


        customerRepository.save(someCustomer);
        if (customerRepository.findById(someCustomer.getCustomerId()).equals(someCustomer)) {
            return "exists";
        }
        return "doesn't exist";
    }
}
