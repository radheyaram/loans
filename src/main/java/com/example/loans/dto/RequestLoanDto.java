package com.example.loans.dto;

import jakarta.validation.constraints.*;


public record RequestLoanDto(
        @NotBlank(message = "Mobile number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
        String mobileNumber,

        @NotBlank(message = "Loan number is required")
        @Pattern(regexp = "^[0-9]{12}$", message = "Loan number must be 12 digits")
        String loanNumber,

        @NotBlank(message = "Loan type  can not be a null or empty")
        String loanType,


        @Positive(message = "Total loan amount must be a positive value")
         int totalLoan,

        @PositiveOrZero(message = "Total loan amount paid should be equal or greater than zero")
        int amountPaid,
        @PositiveOrZero(message = "Total outstanding amount should be equal or greater than zero")
        int outstandingAmount) {
}
