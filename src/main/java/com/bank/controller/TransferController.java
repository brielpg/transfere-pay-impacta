package com.bank.controller;

import com.bank.dto.TransferRequest;
import com.bank.model.Transaction;
import com.bank.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> transfer(@Valid @RequestBody TransferRequest request) {
        Transaction transaction = transferService.transfer(
                request.getFromAccountId(),
                request.getToAccountId(),
                request.getAmount()
        );
        
        return ResponseEntity.ok(Map.of(
                "transactionId", transaction.getId(),
                "fromAccountId", transaction.getFromAccountId(),
                "toAccountId", transaction.getToAccountId(),
                "amount", transaction.getAmount(),
                "timestamp", transaction.getTimestamp().toString()
        ));
    }
}