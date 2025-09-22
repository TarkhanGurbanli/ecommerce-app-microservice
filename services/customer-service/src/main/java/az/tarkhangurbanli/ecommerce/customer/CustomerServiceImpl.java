package az.tarkhangurbanli.ecommerce.customer;

import az.tarkhangurbanli.ecommerce.exception.CustomerNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public String createCustomer(@Valid CustomerRequest request) {
        return repository.save(new Customer(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.address())).getId();
    }

    public void updateCustomer(@Valid CustomerRequest request) {
        var customer = repository.findById(request.id()).
                orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + request.id()));
        mergerCustomer(customer, request);
        repository.save(customer);
    }

    private void mergerCustomer(Customer customer, @Valid CustomerRequest request) {
        if (StringUtils.isNotBlank(request.firstName())) {
            customer.setFirstName(request.firstName());
        }

        if (StringUtils.isNotBlank(request.lastName())) {
            customer.setLastName(request.lastName());
        }

        if (StringUtils.isNotBlank(request.email())) {
            customer.setEmail(request.email());
        }

        if (request.address() != null) {
            customer.setAddress(request.address());
        }
    }

    public List<CustomerResponse> findAllCustomer() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    public void deleteCustomer(@Valid String id) {
        var customer = repository.findById(id).
                orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + id));
        repository.delete(customer);
    }

    public CustomerResponse findCustomerById(@Valid String id) {
        var customer = repository.findById(id).
                orElseThrow(() -> new CustomerNotFoundException("Customer not found: " + id));
        return mapper.toResponse(customer);
    }
}
