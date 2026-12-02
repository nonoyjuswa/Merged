package com.mycompany.myostockmanagement.model;
import java.math.BigDecimal;
public record ProductRegistryModel(int id, String code, String name, String category, String unit, int quantity, int reorderLevel, String rackLocation, BigDecimal unitPrice, String description) {}
