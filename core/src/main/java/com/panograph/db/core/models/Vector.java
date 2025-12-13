package com.panograph.db.core.models;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Map;

@AllArgsConstructor
@EqualsAndHashCode
public class Vector implements Serializable {
    private final long id;
    private final float[] values;
    private final Map<String, Object> metadata;
    private final long timestamp;
}
