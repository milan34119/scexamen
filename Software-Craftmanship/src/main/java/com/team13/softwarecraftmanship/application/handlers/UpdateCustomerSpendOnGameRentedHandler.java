package com.team13.softwarecraftmanship.application.handlers;

import com.team13.softwarecraftmanship.application.commands.UpdateCustomerSpendUseCase;
import com.team13.softwarecraftmanship.domain.events.GameRentedEvent;

public class UpdateCustomerSpendOnGameRentedHandler {

    private final UpdateCustomerSpendUseCase updateCustomerSpendUseCase;

    public UpdateCustomerSpendOnGameRentedHandler(UpdateCustomerSpendUseCase updateCustomerSpendUseCase) {
        this.updateCustomerSpendUseCase = updateCustomerSpendUseCase;
    }

    public void handle(GameRentedEvent event) {
        updateCustomerSpendUseCase.execute(event.customerId(), event.finalPrice());
    }
}
