package com.mycompany.myostockmanagement.model;

import java.time.LocalDate;
import java.util.List;

public record StockIssuanceModel(String referenceNo, LocalDate issuanceDate,
        String issuedTo, String purpose, int issuedByUserId,
        List<IssuanceItem> items) {}
