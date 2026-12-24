package com.example.loans.service;

import com.example.loans.dto.RequestLoanDto;
import com.example.loans.dto.ResponseLoanDto;

public interface ILoanService {

    void createLoan(String mobileNumber);

    ResponseLoanDto fetchLoanDetails(String mobileNumber);

    boolean updateLoan(RequestLoanDto requestLoanDto);

    boolean deleteLoan(String mobileNumber);
}
