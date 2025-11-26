package org.maksaad.transactionservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferRequest {
    private Long sourceAccountId;
    private Long destinationAccountId;
    private Double amount;
}

