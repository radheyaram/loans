package com.example.loans.common.exception.handler;

import com.example.loans.common.constant.LoansConstants;
import com.example.loans.common.dto.ErrorResponseDto;
import com.example.loans.common.exception.custom.LoanAlreadyExistsException;
import com.example.loans.common.exception.custom.LoanNotFoundException;
import com.example.loans.common.dto.ResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<ErrorResponseDto> handleRuntimeException(RuntimeException ex, WebRequest request) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                request.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR,
                LoansConstants.MESSAGE_500,
                Instant.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(LoanAlreadyExistsException.class)
    public ResponseEntity<ResponseDto> handleLoanAlreadyExistException(LoanAlreadyExistsException ex) {
           ResponseDto responseDto = new ResponseDto( "409",ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(responseDto);
    }

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ResponseDto> handleLoanNotFoundException(LoanNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseDto("404", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentException(MethodArgumentNotValidException ex){
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fieldError->{
            errors.put(fieldError.getField(),  fieldError.getDefaultMessage());
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(HandlerMethodValidationException.class)
   public ResponseEntity<Map<String,String>> handleHandlerMethodValidationException(HandlerMethodValidationException ex){
        Map<String,String> errors = new HashMap<>();
        ex.getParameterValidationResults().forEach(parameterValidationResult -> {
          String paramName = parameterValidationResult.getMethodParameter().getParameterName();
           String errorMsg =  parameterValidationResult.getResolvableErrors().stream().map(MessageSourceResolvable::getDefaultMessage).collect(Collectors.joining(", "));
           errors.put(paramName, errorMsg);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
   }

   @ExceptionHandler(NullPointerException.class)
   public ResponseEntity<ErrorResponseDto> handleNullPointerException(
           NullPointerException ex, HttpServletRequest request) {
       return ResponseEntity.internalServerError().body(
               new ErrorResponseDto(
                       request.getRequestURI(),
                       HttpStatus.INTERNAL_SERVER_ERROR,
                       "Something went wrong",
                       Instant.now()
               ));
   }

   @ExceptionHandler(NoResourceFoundException.class)
   public ResponseEntity<ErrorResponseDto> handleNoResourceFoundException(
           NoResourceFoundException ex, HttpServletRequest request) {
       return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
               new ErrorResponseDto(
                       request.getRequestURI(),
                       HttpStatus.NOT_FOUND,
                       "Requested API endpoint does not exist",
                       Instant.now()
               ));
   }

   @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
   public ResponseEntity<ErrorResponseDto> handleMethodNotSupported(
           HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
       ErrorResponseDto errorResponse = new ErrorResponseDto(
               request.getRequestURI(),
               HttpStatus.METHOD_NOT_ALLOWED,
               ex.getMessage(),
               Instant.now()
       );
       return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(errorResponse);
   }

  }
