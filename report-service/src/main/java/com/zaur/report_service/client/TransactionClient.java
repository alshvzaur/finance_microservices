package com.zaur.report_service.client;

import com.zaur.report_service.config.FeignConfig;
import com.zaur.report_service.dto.TransactionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(
        name = "transaction-service",
        url = "${transaction.service.url}",
        configuration = FeignConfig.class)
public interface TransactionClient {

    @GetMapping("transaction/period")
    List<TransactionResponse> getTransactionByPeriod(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
            );
}
