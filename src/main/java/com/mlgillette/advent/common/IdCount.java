package com.mlgillette.advent.common;

import com.google.auto.value.AutoValue;

@AutoValue
public abstract class IdCount {
    public abstract int id();

    public abstract int count();

    public static IdCount create(int id, int count) {
        return new AutoValue_IdCount(id, count);
    }
}
