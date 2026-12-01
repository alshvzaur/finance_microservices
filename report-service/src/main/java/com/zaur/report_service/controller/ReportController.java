package com.zaur.report_service.controller;

import com.zaur.report_service.dto.TransactionResponse;
import com.zaur.report_service.service.ReportService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/report")
public class ReportController {

    ReportService reportService;

    @GetMapping("/test")
    public List<TransactionResponse> getTransactionsReportByPeriod(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
            ){
        return reportService.getTransactionsByPeriod(from,to);
    }

}
