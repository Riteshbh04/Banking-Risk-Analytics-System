package com.banking.risk.controller;

import com.banking.risk.dto.CustomerRiskSummaryResponse;
import com.banking.risk.entity.Customer;
import com.banking.risk.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{customerId}")
    public Customer getCustomerById(@PathVariable Integer customerId) {
        return customerService.getCustomerById(customerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found: " + customerId));
    }

    @GetMapping("/{customerId}/risk-summary")
    public CustomerRiskSummaryResponse getCustomerRiskSummary(
            @PathVariable Integer customerId) {

        return customerService.getCustomerRiskSummary(customerId);
    }
    @PutMapping("/{customerId}/close")
    public Customer closeCustomer(@PathVariable Integer customerId) {
        return customerService.closeCustomer(customerId);
    }

    @PutMapping("/{customerId}/deceased")
    public Customer markCustomerDeceased(@PathVariable Integer customerId) {
        return customerService.markCustomerDeceased(customerId);
    }
}