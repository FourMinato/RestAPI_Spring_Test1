package com.siriwat.restapi.dto;

import java.math.BigDecimal;

public class TransactionRequest {

    private String userId;
    private BigDecimal amount;

    public TransactionRequest() {

    }

    public TransactionRequest(String userId, BigDecimal amount) {
        this.userId = userId;
        this.amount = amount;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

}
