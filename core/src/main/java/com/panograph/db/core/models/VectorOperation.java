package com.panograph.db.core.models;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class VectorOperation {
    public enum Type { INSERT, UPDATE, DELETE, CREATE_INDEX }

    private final Type type;
    private final String collection;
    private final Vector vector;
    private final long offset; // Для WAL
}
