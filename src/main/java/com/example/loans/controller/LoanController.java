package com.example.loans.controller;



import com.example.loans.common.constant.LoansConstants;
import com.example.loans.common.dto.LoansContactInfoDto;
import com.example.loans.common.dto.ResponseDto;
import com.example.loans.dto.RequestLoanDto;
import com.example.loans.service.ILoanService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.example.loans.dto.ResponseLoanDto ;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
@RefreshScope
public class LoanController {

    private final ILoanService loanService;
    private final Environment environment;
    private final LoansContactInfoDto loansContactInfoDto;

    @Value("${build.version}")
    private  String imageVersion;


    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createLoan(@Valid @RequestParam
                                                  @NotBlank(message = "Mobile number is required")
                                                  @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
                                                  String mobileNumber) {
        loanService.createLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(LoansConstants.STATUS_201, LoansConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<ResponseLoanDto> fetchLoanDetails(@RequestParam
                                                            @NotBlank(message = "Mobile number is required")
                                                             @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
                                                            String mobileNumber) {
        ResponseLoanDto responseLoanDto = loanService.fetchLoanDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(responseLoanDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateLoanDetails(@Valid @RequestBody RequestLoanDto requestLoanDto) {
        boolean isUpdated = loanService.updateLoan(requestLoanDto);
        if (!isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(LoansConstants.STATUS_417, LoansConstants.MESSAGE_417_UPDATE));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(LoansConstants.STATUS_200, LoansConstants.MESSAGE_200));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteLoan(@Valid @RequestParam
                                                  @NotBlank(message = "Mobile number is required")
                                                  @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
                                                  String mobileNumber) {
        boolean isDeleted = loanService.deleteLoan(mobileNumber);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(LoansConstants.STATUS_417, LoansConstants.MESSAGE_417_DELETE));
        }
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseDto(LoansConstants.STATUS_200, LoansConstants.MESSAGE_200_DELETE));
    }


    @GetMapping("/greeting")
    public ResponseEntity<Map<String,String>> getGreeting() {
        return ResponseEntity.ok(Map.of("greeting", environment.getProperty("HELLO_WORLD", "Hello World!")));
    }

    @GetMapping("/build-info")
    public ResponseEntity<String> getImageVersion() {
        return ResponseEntity.ok(imageVersion);
    }

    @GetMapping("/contact-info")
    public ResponseEntity<LoansContactInfoDto> getAccountsContactInfo() {
        return ResponseEntity.ok(loansContactInfoDto);
    }

}
