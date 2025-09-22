package az.tarkhangurbanli.ecommerce.customer;

import jakarta.validation.Valid;

import java.util.List;

public interface CustomerService {

    String createCustomer(@Valid CustomerRequest request);

    void updateCustomer(@Valid CustomerRequest request);

    void deleteCustomer(String id);

    CustomerResponse findCustomerById(String id);

    List<CustomerResponse> findAllCustomer();

}
