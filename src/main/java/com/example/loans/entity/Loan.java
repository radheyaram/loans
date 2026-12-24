package com.example.loans.entity;

import com.example.loans.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "loans")
@AllArgsConstructor
@NoArgsConstructor
@Setter @Getter @ToString
public class Loan extends BaseEntity {
  @Id
  @GeneratedValue(strategy =  GenerationType.IDENTITY)
  @Column(name = "loan_id",nullable = false)
  private Long loanId;

  @Column(name = "mobile_number",unique = true, nullable = false)
  private String mobileNumber;

  @Column(name = "loan_number",nullable = false,unique = true)
  private String loanNumber ;

  @Column(name = "loan_type",nullable = false)
  private String loanType;

  @Column(name = "total_loan",nullable = false)
  private int totalLoan;

  @Column(name = "amount_paid",nullable = false)
  private int amountPaid;

  @Column(name = "outstanding_amount",nullable = false)
  private int outstandingAmount;
}
