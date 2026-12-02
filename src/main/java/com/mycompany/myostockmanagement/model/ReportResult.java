package com.mycompany.myostockmanagement.model;

import java.util.List;

/** Immutable tabular result used by the Reports screen. */
public record ReportResult(String title, String[] columns, List<Object[]> rows) {
    public ReportResult {
        columns = columns == null ? new String[0] : columns.clone();
        rows = rows == null ? List.of() : List.copyOf(rows);
    }
    @Override public String[] columns() { return columns.clone(); }
}
