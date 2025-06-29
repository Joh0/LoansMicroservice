package com.eazybytes.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(
        name = "Loans",
        description = "Schema to hold Loan information"
)
@Data
public class LoanDto {

    @NotEmpty(message = "Mobile Number cannot be null or empty")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile Number must be 10 digits")
    @Schema(
            description = "Mobile Number of Customer",
            example = "4365327698"
    )
    private String mobileNumber;

    @NotEmpty(message = "Loan Number cannot be null or empty")
    @Pattern(regexp = "^$|[0-9]{12}", message = "Mobile Number must be 12 digits")
    @Schema(
            description = "Loan Number of Customer",
            example = "548732457654"
    )
    private String loanNumber;

    @NotEmpty(message = "Loan Type cannot be null or empty")
    @Schema(
            description = "Type of the loan",
            example = "Home Loan"
    )
    private String loanType;

    @PositiveOrZero(message = "Total loan amount should be equal or greater than zero")
    @Schema(
            description = "Total Loan Amount",
            example = "1000000"
    )
    private int totalLoan;

    @PositiveOrZero(message = "Total loan amount paid should be equal or greater than zero")
    @Schema(
            description = "Total Loan Amount Paid",
            example = "1000"
    )
    private int amountPaid;

    @PositiveOrZero(message = "Total outstanding amount should be equal or greater than zero")
    @Schema(
            description = "Total Loan Amount Paid",
            example = "99000"
    )
    private int outstandingAmount;

}
