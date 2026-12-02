package com.mycompany.myostockmanagement.model;
import java.math.BigDecimal;
public record StockTransferLine(int productId,int quantity,BigDecimal unitCost,BigDecimal subtotal) {}
