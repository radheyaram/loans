package com.example.loans.mapper;

import com.example.loans.dto.RequestLoanDto;
import com.example.loans.dto.ResponseLoanDto;
import com.example.loans.entity.Loan;
import org.springframework.beans.BeanUtils;

public class LoanMapper {

    private LoanMapper() {
    }

    public static Loan mapToEntity(RequestLoanDto requestLoanDto, Loan loan) {
        BeanUtils.copyProperties(requestLoanDto, loan);
        return loan;
    }

    public static ResponseLoanDto mapToResponseDto(Loan loan) {
        return new ResponseLoanDto(
                loan.getMobileNumber(),
                loan.getLoanNumber(),
                loan.getLoanType(),
                loan.getTotalLoan(),
                loan.getAmountPaid(),
                loan.getOutstandingAmount());
    }

}
