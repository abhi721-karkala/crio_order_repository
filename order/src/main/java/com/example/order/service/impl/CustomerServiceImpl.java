package com.example.order.service.impl;
import com.example.order.dto.request.CreateCustomerRequest;
import com.example.order.dto.request.UpdateCustomerRequest;
import com.example.order.dto.response.CustomerResponse;
import com.example.order.dto.response.GenericResponse;
import com.example.order.entitity.Customer;
import com.example.order.repository.CustomerRepository;
import com.example.order.service.CustomerService;
import io.micrometer.common.util.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.Objects;
import java.util.Optional;


@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public ResponseEntity<GenericResponse> createCustomer(CreateCustomerRequest createCustomerRequest) {
        Optional<Customer> customer= customerRepository.findByEmailAndPhone(createCustomerRequest.getEmail(), createCustomerRequest.getPhone());

        if (customer.isPresent()) {
            GenericResponse genericResponse = new GenericResponse();
            genericResponse.setStatus(HttpStatus.CONFLICT.value());
            genericResponse.setMessage("Customer already exists");
            return new ResponseEntity<>(genericResponse, HttpStatus.CONFLICT);
        }

        try {
            saveCustomer(createCustomerRequest);
            return new ResponseEntity<>(new GenericResponse(HttpStatus.CREATED.value(),"Customer created successfully!!",null), HttpStatus.CREATED);
        }catch (Exception e){
            GenericResponse genericResponse = new GenericResponse();
            genericResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            genericResponse.setMessage(e.getMessage());
            return new ResponseEntity<>(genericResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<GenericResponse> getCustomer(Long customerId) {
        Optional<Customer> customerDetails= customerRepository.findById(customerId);

        if(customerDetails.isPresent()) {
            CustomerResponse customerResponse= setCustomerResponse(customerDetails.get());
            return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),null,customerResponse), HttpStatus.OK);
        }

        return new ResponseEntity<>(new GenericResponse(HttpStatus.NOT_FOUND.value(),"No Data Found",null), HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<GenericResponse> updateCustomer(Long customerId, UpdateCustomerRequest updateCustomerRequest) {

        Optional<Customer> customerData= customerRepository.findById(customerId);

        if(customerData.isPresent()) {
            Customer customer= customerData.get();

            if(StringUtils.isNotBlank(updateCustomerRequest.getEmail())) {
                customer.setEmail(updateCustomerRequest.getEmail());
            }

            if(StringUtils.isNotBlank(updateCustomerRequest.getPhone())) {
                customer.setPhone(updateCustomerRequest.getPhone());
            }

            if(StringUtils.isNotBlank(updateCustomerRequest.getAddress())) {
                customer.setAddress(updateCustomerRequest.getAddress());
            }

            if(StringUtils.isNotBlank(updateCustomerRequest.getName())){
                customer.setName(updateCustomerRequest.getName());
            }

            return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),"Updated Successfully!!",null), HttpStatus.OK);
        }

        return new ResponseEntity<>(new GenericResponse(HttpStatus.NOT_FOUND.value(),"User does not exist",null), HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<GenericResponse> deleteCustomer(Long customerId) {

        Optional<Customer> customerDetails= customerRepository.findById(customerId);

        if(customerDetails.isPresent()) {
            customerRepository.deleteById(customerId);
            return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),"User data purged.",null), HttpStatus.OK);
        }

        return new ResponseEntity<>(new GenericResponse(HttpStatus.NOT_FOUND.value(),"No Data Found",null), HttpStatus.NOT_FOUND);
    }

    private void saveCustomer(CreateCustomerRequest createCustomerRequest) {
        Customer customerData= new Customer();
        customerData.setEmail(createCustomerRequest.getEmail());
        customerData.setPhone(createCustomerRequest.getPhone());
        customerData.setAddress(createCustomerRequest.getAddress());
        customerData.setName(createCustomerRequest.getName());

        customerRepository.save(customerData);
    }

    private CustomerResponse setCustomerResponse(Customer customer){
        CustomerResponse customerResponse= new CustomerResponse();
        customerResponse.setName(customer.getName());
        customerResponse.setAddress(customer.getAddress());
        customerResponse.setPhone(customer.getPhone());

        if(Objects.nonNull(customer.getOrders()) && !customer.getOrders().isEmpty()) {
            customerResponse.setOrders(customer.getOrders());
        }

        return customerResponse;
    }
}
