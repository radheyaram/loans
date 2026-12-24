package com.example.loans.service.impl;

import com.example.loans.common.constant.LoansConstants;
import com.example.loans.common.exception.custom.LoanAlreadyExistsException;
import com.example.loans.common.exception.custom.LoanNotFoundException;
import com.example.loans.dto.RequestLoanDto;
import com.example.loans.dto.ResponseLoanDto;
import com.example.loans.entity.Loan;
import com.example.loans.mapper.LoanMapper;
import com.example.loans.repository.LoanRepository;
import com.example.loans.service.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoanServiceImpl implements ILoanService {

    private final LoanRepository loanRepository;

    @Override
    @Transactional
    public void createLoan(String mobileNumber) {
        boolean isLoanExist = loanRepository.existsByMobileNumber(mobileNumber);
        if (isLoanExist) {
            throw new LoanAlreadyExistsException("Loan already exists with mobile number: " + mobileNumber);
        }
        loanRepository.save(this.createNewLoan(mobileNumber));
    }

    @Override
    public ResponseLoanDto fetchLoanDetails(String mobileNumber) {
        Loan loan = loanRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new LoanNotFoundException(
                        "Loan does not exist with mobile number: " + mobileNumber));
        return LoanMapper.mapToResponseDto(loan);
    }

    @Override
    @Transactional
    public boolean updateLoan(RequestLoanDto requestLoanDto) {
        Loan existedLoan = loanRepository.findByLoanNumber(requestLoanDto.loanNumber()).orElseThrow(() -> new LoanNotFoundException(
                "Loan does not exist with loan number: " + requestLoanDto.loanNumber()));
        Loan mapedLoan = LoanMapper.mapToEntity(requestLoanDto, existedLoan);
        Loan savedLoan = loanRepository.save(mapedLoan);
        return savedLoan.getLoanId() != null;
    }

    @Override
    @Transactional
    public boolean deleteLoan(String mobileNumber) {
        Loan loan = loanRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new LoanNotFoundException(
                        "Loan does not exist with mobile number: " + mobileNumber));
        loanRepository.delete(loan);
        return true;
    }

    private Loan createNewLoan(String mobileNumber) {
        Loan newLoan = new Loan();
        String loanNumber = String.valueOf(100_000_000_000L + new Random().nextLong(900_000_000_000L));
        newLoan.setLoanNumber(loanNumber);
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }
}
