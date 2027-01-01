package com.google.common.collect;

import defpackage.rv;
import defpackage.xz8;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class DiscreteDomain$LongDomain extends f0 implements Serializable {
    public static final DiscreteDomain$LongDomain a = new DiscreteDomain$LongDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$LongDomain() {
        super(true);
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.f0
    public long distance(Long l, Long l2) {
        long jLongValue = l2.longValue() - l.longValue();
        if (l2.longValue() > l.longValue() && jLongValue < 0) {
            return Long.MAX_VALUE;
        }
        if (l2.longValue() >= l.longValue() || jLongValue <= 0) {
            return jLongValue;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.f0
    public Long maxValue() {
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.collect.f0
    public Long minValue() {
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.f0
    public Long next(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue + 1);
    }

    @Override // com.google.common.collect.f0
    public Long offset(Long l, long j) {
        rv.l(j);
        long jLongValue = l.longValue() + j;
        if (jLongValue < 0) {
            xz8.j(l.longValue() < 0, "overflow");
        }
        return Long.valueOf(jLongValue);
    }

    @Override // com.google.common.collect.f0
    public Long previous(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue - 1);
    }

    public String toString() {
        return "DiscreteDomain.longs()";
    }
}
