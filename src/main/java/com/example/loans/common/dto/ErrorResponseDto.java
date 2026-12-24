package com.example.loans.common.dto;

import org.springframework.http.HttpStatus;
import java.time.Instant;

public record ErrorResponseDto(String apiPath,
                               HttpStatus errorCode,
                               String errorMsg,
                               Instant errorTime) {

}
