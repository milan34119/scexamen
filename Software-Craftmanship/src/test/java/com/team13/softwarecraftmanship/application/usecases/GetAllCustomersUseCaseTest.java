package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.queries.GetAllCustomersUseCase;
import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetAllCustomersUseCaseTest {

    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    GetAllCustomersUseCase useCase;

    @Test
    void returnsAllCustomers() {
        List<Customer> customers = List.of(mock(Customer.class), mock(Customer.class));

        when(customerRepository.findAll()).thenReturn(customers);

        List<Customer> result = useCase.execute();

        assertEquals(customers, result);
        verify(customerRepository).findAll();
    }
}
