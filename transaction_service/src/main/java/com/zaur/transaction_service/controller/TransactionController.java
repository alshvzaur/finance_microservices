package com.zaur.transaction_service.controller;


import com.zaur.transaction_service.dto.BalanceResponse;
import com.zaur.transaction_service.dto.TransactionRequest;
import com.zaur.transaction_service.dto.TransactionResponse;
import com.zaur.transaction_service.exception.TransactionNotFoundException;
import com.zaur.transaction_service.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/transaction")
public class TransactionController {

    TransactionService transactionService;

    @PostMapping("/add")
    public TransactionResponse addTransaction(@Valid @RequestBody TransactionRequest transactionRequest) {
        return transactionService.addTransaction(transactionRequest);
    }

    @DeleteMapping("/{id}")
    public void  deleteTransaction(@PathVariable UUID id) throws TransactionNotFoundException {
        transactionService.deleteTransactionById(id);
    }

    @GetMapping("/{id}")
    public TransactionResponse findTransactionById(@PathVariable UUID id) {
        return transactionService.getTransaction(id);
    }

    @GetMapping("/my")
    public List<TransactionResponse> findTransactionByUser() {
        return transactionService.getMyTransactions();
    }

    @GetMapping("/summary")
    public List<BalanceResponse> getSummary() {
        return transactionService.getSummary();
    }

    @GetMapping("/period")
    public List<TransactionResponse> getTransactionsByPeriod(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to) {
        return transactionService.getTransactionsBetweenDates(from, to);
    }
}
