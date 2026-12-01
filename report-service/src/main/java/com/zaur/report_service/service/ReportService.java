package com.zaur.report_service.service;

import com.zaur.report_service.client.TransactionClient;
import com.zaur.report_service.dto.TransactionResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReportService {

    TransactionClient transactionClient;

    public List<TransactionResponse> getTransactionsByPeriod(LocalDate from, LocalDate to){
        return transactionClient.getTransactionByPeriod(from, to);
    }
}
