package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f0 {
    final boolean supportsFastOffset;

    public f0(boolean z) {
        this.supportsFastOffset = z;
    }

    public static f0 bigIntegers() {
        return DiscreteDomain$BigIntegerDomain.a;
    }

    public static f0 integers() {
        return DiscreteDomain$IntegerDomain.a;
    }

    public static f0 longs() {
        return DiscreteDomain$LongDomain.a;
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j);

    public abstract Comparable previous(Comparable comparable);

    public f0() {
        this(false);
    }
}
