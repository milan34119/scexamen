package com.team13.softwarecraftmanship.application.usecases;

import com.team13.softwarecraftmanship.application.commands.UpdateCustomerSpendUseCase;
import com.team13.softwarecraftmanship.domain.model.*;
import com.team13.softwarecraftmanship.domain.repository.CustomerRepository;
import com.team13.softwarecraftmanship.domain.service.SpendingBasedLoyaltyPolicy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateCustomerSpendUseCaseTest {

    @Mock CustomerRepository customerRepository;
    @Mock SpendingBasedLoyaltyPolicy loyaltyPolicy;

    @InjectMocks UpdateCustomerSpendUseCase useCase;

    @Test
    void returnsNullWhenCustomerNotFound() {
        when(customerRepository.findById(1L)).thenReturn(null);

        assertNull(useCase.execute(1L, 50.0));
    }

    @Test
    void returnsCustomerWhenNoCardPresent() {
        Customer customer = mock(Customer.class);
        when(customer.hasCustomerCard()).thenReturn(false);
        when(customerRepository.findById(1L)).thenReturn(customer);

        assertSame(customer, useCase.execute(1L, 100));
        verify(customer, never()).getCustomerCard();
    }

    @Test
    void increasesSpendAndUpdatesTier() {
        CustomerCard card = new CustomerCard(0, CardTier.BRONZE);
        Customer customer = mock(Customer.class);

        when(customer.hasCustomerCard()).thenReturn(true);
        when(customer.getCustomerCard()).thenReturn(card);

        when(customerRepository.findById(1L)).thenReturn(customer);
        when(loyaltyPolicy.determineTier(card)).thenReturn(CardTier.SILVER);
        when(customerRepository.save(customer)).thenReturn(customer);

        Customer result = useCase.execute(1L, 100);

        assertEquals(100, card.getTotalSpend());
        assertEquals(CardTier.SILVER, card.getTier());
        assertSame(customer, result);
    }
}
