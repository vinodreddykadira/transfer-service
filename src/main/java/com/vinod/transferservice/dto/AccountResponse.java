package com.vinod.transferservice.dto;

import java.math.BigDecimal;

public record AccountResponse(Long id, String accountNumber,
                              String holderName, BigDecimal balance) {
}
