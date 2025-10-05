package guru.springframework.spring6restmvc.controller;

import guru.springframework.spring6restmvc.repositories.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CustomerControllerIT {

    @Autowired
    private CustomerController customerController;

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void getCustomerList() {
        var customers = customerController.listAllCustomers();

        assertNotNull(customers);
        assertThat(customers.size()).isEqualTo(3);
    }

    @Rollback
    @Transactional
    @Test
    void whenGetCustomers_shouldReturnEmptyList() {
        customerRepository.deleteAll();
        var customers = customerController.listAllCustomers();

        assertNotNull(customers);
        assertTrue(customers.isEmpty());
    }

    @Test
    void getCustomerById() {
        var firstCustomer = customerRepository.findAll().getFirst();

        var customer = customerController.getCustomerById(firstCustomer.getId());

        assertNotNull(customer);
    }

    @Test
    void whenGetCustomerById_shouldThrowException() {
        assertThrows(NotFoundException.class, () -> customerController.getCustomerById(UUID.randomUUID()));
    }

}