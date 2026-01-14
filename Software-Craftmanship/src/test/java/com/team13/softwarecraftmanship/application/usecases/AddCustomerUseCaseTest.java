package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.AddCustomerUseCase;
import com.team13.softwarecraftmanship.domain.model.CardTier;
import com.team13.softwarecraftmanship.domain.model.Customer;
import com.team13.softwarecraftmanship.domain.model.CustomerCard;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddCustomerUseCaseTest {

    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    AddCustomerUseCase useCase;

    @Test
    void throwsExceptionWhenEmailAlreadyExists() {
        when(customerRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(new Customer.Builder().email("test@example.com").build()));

        assertThrows(IllegalStateException.class,
                () -> useCase.execute("John", "test@example.com", false)
        );
    }

    @Test
    void savesCustomerWithoutCardWhenFlagIsFalse() {
        when(customerRepository.findByEmail("john@example.com"))
                .thenReturn(Optional.empty());

        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Customer customer = useCase.execute("John", "john@example.com", false);

        assertNotNull(customer);
        assertFalse(customer.hasCustomerCard());
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void savesCustomerWithCardWhenFlagIsTrue() {
        when(customerRepository.findByEmail("john@example.com"))
                .thenReturn(Optional.empty());

        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Customer customer = useCase.execute("John", "john@example.com", true);

        assertNotNull(customer);
        assertTrue(customer.hasCustomerCard());
        assertEquals(CardTier.BRONZE, customer.getCustomerCard().getTier());
        verify(customerRepository).save(any(Customer.class));
    }
}
