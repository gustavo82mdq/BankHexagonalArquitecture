package com.bank.infrastructure.adapters.input.rest;

import com.bank.application.usecases.TransferUseCase;
import com.bank.domain.entity.Transfer;
import com.bank.infrastructure.adapters.input.rest.models.request.TransferRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfer")
public class TransferRestAdapter {

    private final TransferUseCase transferUseCase;

    public TransferRestAdapter(TransferUseCase transferUseCase) {
        this.transferUseCase = transferUseCase;
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    public Transfer getTransferById(@PathVariable("id") String id) {
        return transferUseCase.getTransferById(id);
    }

    @PostMapping(produces = "application/json", consumes = "application/json")
    public Transfer createTransfer(@RequestBody TransferRequest transferRequest) {
        return transferUseCase.createTransfer(
                transferRequest.fromAccountId(),
                transferRequest.toAccountId(),
                transferRequest.amount()
        );
    }
}
