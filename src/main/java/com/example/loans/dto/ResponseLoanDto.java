package com.example.loans.dto;

public record ResponseLoanDto(
        String mobileNumber,
        String loanNumber,
        String loanType,
        int totalLoan,
        int amountPaid,
        int outstandingAmount) {
}
